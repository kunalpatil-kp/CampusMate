package com.campusmate.server;

import com.campusmate.calculator.ScientificCalculator;
import com.campusmate.courses.Course;
import com.campusmate.exceptions.CourseFullException;
import com.campusmate.exceptions.EnrollmentService;
import com.campusmate.exceptions.StudentNotFoundException;
import com.campusmate.file.ResumeProcessor;
import com.campusmate.file.ResumeProcessor.ParsedResume;
import com.campusmate.stream.StreamOperations;
import com.campusmate.students.Student;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import java.io.*;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * CampusHttpServer — Lightweight Built-in HTTP Server
 * 
 * Strictly uses Java standard library (com.sun.net.httpserver.HttpServer).
 * ZERO external frameworks, zero Spring Boot, zero Jakarta EE.
 * 
 * Responsibilities:
 * 1. Serves the Vanilla HTML, CSS, and JS static files from the 'web/' directory.
 * 2. Bridges UI requests to the Core Java ScientificCalculator overloaded methods.
 */
public class CampusHttpServer {

    private static final int DEFAULT_PORT = 8080;
    private final int port;
    private final ScientificCalculator calculator;
    private final EnrollmentService enrollmentService;
    private HttpServer server;

    public CampusHttpServer() {
        this(DEFAULT_PORT);
    }

    public CampusHttpServer(int port) {
        this.port = port;
        this.calculator = new ScientificCalculator();
        this.enrollmentService = new EnrollmentService();
    }

    /**
     * Starts the built-in HTTP server.
     */
    public void start() throws IOException {
        server = HttpServer.create(new InetSocketAddress(port), 0);

        // 1. Static file handler (serves HTML, CSS, JS)
        server.createContext("/", new StaticFileHandler());

        // 2. API handler connecting calculator UI to Java ScientificCalculator
        server.createContext("/api/calculate", new CalculatorApiHandler(calculator));

        // 3. API handler connecting Smart Devices UI to Java ControllableDevice interfaces
        server.createContext("/api/devices", new DeviceApiHandler());

        // 4. API handler connecting Train Ticket Reservation to Java synchronized booking
        server.createContext("/api/reservation", new ReservationApiHandler());

        // 5. API handler connecting Collections UI to Java CampusCollectionsManager
        server.createContext("/api/collections", new CollectionsApiHandler());

        // 6. API handler connecting Exception Handling UI to Java EnrollmentService
        server.createContext("/api/enroll", new EnrollmentApiHandler(enrollmentService));

        // 7. API handler connecting Stream API UI to Java StreamOperations
        server.createContext("/api/stream", new StreamApiHandler());

        // 8. API handler connecting Resume Processor UI to Java ResumeProcessor
        server.createContext("/api/resume", new ResumeApiHandler());

        server.setExecutor(null); // default executor
        server.start();

        System.out.println("======================================================================");
        System.out.println(" 🌐 CampusMate Built-in Web Server Started Successfully!");
        System.out.println("    Local Access URL: http://localhost:" + port);
        System.out.println("    Zero external frameworks (Pure Core Java HttpServer)");
        System.out.println("======================================================================");
    }

    public void stop() {
        if (server != null) {
            server.stop(0);
            System.out.println("CampusMate server stopped.");
        }
    }

    /**
     * Handler to bridge web UI calculator requests to Java ScientificCalculator methods.
     */
    static class CalculatorApiHandler implements HttpHandler {
        private final ScientificCalculator calculator;

        public CalculatorApiHandler(ScientificCalculator calculator) {
            this.calculator = calculator;
        }

        @Override
        public void handle(HttpExchange exchange) throws IOException {
            // Set CORS headers so local requests work reliably
            exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
            exchange.getResponseHeaders().set("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
            exchange.getResponseHeaders().set("Access-Control-Allow-Headers", "Content-Type");
            exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");

            if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(204, -1);
                return;
            }

            String query = exchange.getRequestURI().getQuery();
            Map<String, String> params = parseQueryParams(query);

            String op = params.get("op");
            String responseJson;
            int statusCode = 200;

            try {
                if (op == null) {
                    throw new IllegalArgumentException("Missing 'op' parameter.");
                }

                op = op.trim().toLowerCase();

                // Case 1: Integer Addition or Subtraction
                if (op.equals("+") || op.equals("-")) {
                    int a = Integer.parseInt(params.getOrDefault("a", "0"));
                    int b = Integer.parseInt(params.getOrDefault("b", "0"));
                    // Calls overloaded calculate(int, int, String)
                    int result = calculator.calculate(a, b, op);
                    responseJson = String.format("{\"success\":true,\"result\":%d,\"signature\":\"calculate(int, int, String)\",\"op\":\"%s\"}", result, op);
                }
                // Case 2: Trigonometric Functions
                else if (op.equals("sin") || op.equals("cos") || op.equals("tan")) {
                    double angle = Double.parseDouble(params.getOrDefault("angle", "0"));
                    // Calls overloaded calculate(String, double)
                    double result = calculator.calculate(op, angle);
                    responseJson = String.format("{\"success\":true,\"result\":%.6f,\"signature\":\"calculate(String, double)\",\"op\":\"%s\",\"angle\":%.2f}", result, op, angle);
                }
                // Case 3: Logarithmic Functions
                else if (op.equals("log10") || op.equals("ln") || op.equals("log")) {
                    double val = Double.parseDouble(params.getOrDefault("val", "1"));
                    // Calls overloaded calculate(double, String)
                    double result = calculator.calculate(val, op);
                    responseJson = String.format("{\"success\":true,\"result\":%.6f,\"signature\":\"calculate(double, String)\",\"op\":\"%s\",\"val\":%.4f}", result, op, val);
                }
                // Case 4: Matrix Addition (formatted as CSV rows: e.g. 1,2;3,4)
                else if (op.equals("matrix")) {
                    int[][] matA = parseMatrix(params.get("a"));
                    int[][] matB = parseMatrix(params.get("b"));
                    // Calls overloaded calculate(int[][], int[][])
                    int[][] sum = calculator.calculate(matA, matB);
                    responseJson = String.format("{\"success\":true,\"result\":\"%s\",\"signature\":\"calculate(int[][], int[][])\"}", formatMatrixString(sum));
                } else {
                    throw new IllegalArgumentException("Unsupported operation: " + op);
                }
            } catch (Exception ex) {
                statusCode = 400;
                responseJson = String.format("{\"success\":false,\"error\":\"%s\"}", escapeJson(ex.getMessage()));
            }

            byte[] responseBytes = responseJson.getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(statusCode, responseBytes.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(responseBytes);
            }
        }

        private int[][] parseMatrix(String str) {
            if (str == null || str.trim().isEmpty()) {
                throw new IllegalArgumentException("Matrix parameter cannot be empty.");
            }
            String[] rows = str.trim().split(";");
            int[][] mat = new int[rows.length][];
            for (int i = 0; i < rows.length; i++) {
                String[] cols = rows[i].trim().split(",");
                mat[i] = new int[cols.length];
                for (int j = 0; j < cols.length; j++) {
                    mat[i][j] = Integer.parseInt(cols[j].trim());
                }
            }
            return mat;
        }

        private String formatMatrixString(int[][] matrix) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < matrix.length; i++) {
                if (i > 0) sb.append(";");
                for (int j = 0; j < matrix[i].length; j++) {
                    if (j > 0) sb.append(",");
                    sb.append(matrix[i][j]);
                }
            }
            return sb.toString();
        }

        private String escapeJson(String s) {
            if (s == null) return "";
            return s.replace("\"", "\\\"").replace("\n", " ");
        }

        private Map<String, String> parseQueryParams(String query) {
            Map<String, String> map = new HashMap<>();
            if (query == null || query.isEmpty()) return map;

            String[] pairs = query.split("&");
            for (String pair : pairs) {
                int idx = pair.indexOf("=");
                try {
                    String key = idx > 0 ? URLDecoder.decode(pair.substring(0, idx), "UTF-8") : pair;
                    String value = idx > 0 && pair.length() > idx + 1 ? URLDecoder.decode(pair.substring(idx + 1), "UTF-8") : "";
                    map.put(key, value);
                } catch (Exception ignored) {
                }
            }
            return map;
        }
    }

    /**
     * Serves static HTML, CSS, and JS files from the project 'web' directory.
     */
    static class StaticFileHandler implements HttpHandler {
        private final File webRoot = new File("web");

        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String path = exchange.getRequestURI().getPath();
            if (path == null || path.equals("/")) {
                path = "/index.html";
            }

            File requestedFile = new File(webRoot, path.substring(1)).getCanonicalFile();

            // Prevent path traversal
            if (!requestedFile.getPath().startsWith(webRoot.getCanonicalPath())) {
                send404(exchange);
                return;
            }

            if (!requestedFile.exists() || requestedFile.isDirectory()) {
                send404(exchange);
                return;
            }

            String contentType = getContentType(requestedFile.getName());
            exchange.getResponseHeaders().set("Content-Type", contentType);

            byte[] fileBytes = Files.readAllBytes(requestedFile.toPath());
            exchange.sendResponseHeaders(200, fileBytes.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(fileBytes);
            }
        }

        private void send404(HttpExchange exchange) throws IOException {
            String msg = "404 Not Found";
            exchange.sendResponseHeaders(404, msg.length());
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(msg.getBytes());
            }
        }

        private String getContentType(String filename) {
            if (filename.endsWith(".html")) return "text/html; charset=UTF-8";
            if (filename.endsWith(".css")) return "text/css; charset=UTF-8";
            if (filename.endsWith(".js")) return "application/javascript; charset=UTF-8";
            if (filename.endsWith(".png")) return "image/png";
            if (filename.endsWith(".svg")) return "image/svg+xml";
            return "text/plain; charset=UTF-8";
        }
    }

    /**
     * Handler to bridge web UI Smart Devices to Java ControllableDevice & InternetEnabled interfaces.
     */
    static class DeviceApiHandler implements HttpHandler {
        private final com.campusmate.device.SmartTV tv = new com.campusmate.device.SmartTV("Seminar Hall");
        private final com.campusmate.device.SmartFridge fridge = new com.campusmate.device.SmartFridge("Campus Cafeteria");
        private final com.campusmate.device.SmartAC ac = new com.campusmate.device.SmartAC("Computer Lab");

        @Override
        public void handle(HttpExchange exchange) throws IOException {
            exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
            exchange.getResponseHeaders().set("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
            exchange.getResponseHeaders().set("Access-Control-Allow-Headers", "Content-Type");
            exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");

            if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(204, -1);
                return;
            }

            String query = exchange.getRequestURI().getQuery();
            Map<String, String> params = parseQueryParams(query);

            String devName = params.getOrDefault("device", "").toLowerCase();
            String action = params.getOrDefault("action", "status").toLowerCase();

            // Demonstrate using the ControllableDevice interface reference
            com.campusmate.device.ControllableDevice device = null;
            if (devName.equals("tv")) device = tv;
            else if (devName.equals("fridge")) device = fridge;
            else if (devName.equals("ac")) device = ac;

            String responseJson;
            if (device != null) {
                if (action.equals("poweron")) {
                    device.powerOn(); // Interface method call
                } else if (action.equals("poweroff")) {
                    device.powerOff(); // Interface method call
                } else if (action.equals("wifi") && device instanceof com.campusmate.device.InternetEnabled) {
                    ((com.campusmate.device.InternetEnabled) device).connectWiFi();
                }

                device.statusReport();
                responseJson = String.format("{\"success\":true,\"device\":\"%s\",\"action\":\"%s\",\"interface\":\"ControllableDevice\"}", devName, action);
            } else {
                responseJson = "{\"success\":false,\"error\":\"Unknown device. Choose tv, fridge, or ac.\"}";
            }

            byte[] responseBytes = responseJson.getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, responseBytes.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(responseBytes);
            }
        }

        private Map<String, String> parseQueryParams(String query) {
            Map<String, String> map = new HashMap<>();
            if (query == null || query.isEmpty()) return map;

            String[] pairs = query.split("&");
            for (String pair : pairs) {
                int idx = pair.indexOf("=");
                try {
                    String key = idx > 0 ? URLDecoder.decode(pair.substring(0, idx), "UTF-8") : pair;
                    String value = idx > 0 && pair.length() > idx + 1 ? URLDecoder.decode(pair.substring(idx + 1), "UTF-8") : "";
                    map.put(key, value);
                } catch (Exception ignored) {
                }
            }
            return map;
        }
    }

    /**
     * Handler to bridge web UI Train Reservation desk to Java synchronized TrainReservation.
     */
    static class ReservationApiHandler implements HttpHandler {
        private com.campusmate.threading.TrainReservation trainReservation =
                new com.campusmate.threading.TrainReservation("Campus Superfast (Express-1205)", 10);

        @Override
        public void handle(HttpExchange exchange) throws IOException {
            exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
            exchange.getResponseHeaders().set("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
            exchange.getResponseHeaders().set("Access-Control-Allow-Headers", "Content-Type");
            exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");

            if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(204, -1);
                return;
            }

            String query = exchange.getRequestURI().getQuery();
            Map<String, String> params = parseQueryParams(query);

            String action = params.getOrDefault("action", "book").toLowerCase();
            String passenger = params.getOrDefault("passenger", "Student Traveler");

            String responseJson;
            if (action.equals("reset")) {
                trainReservation = new com.campusmate.threading.TrainReservation("Campus Superfast (Express-1205)", 10);
                responseJson = "{\"success\":true,\"action\":\"reset\",\"available\":10,\"total\":10}";
            } else {
                // Synchronized booking call
                boolean success = trainReservation.bookTicket(passenger);
                int available = trainReservation.getAvailableTickets();
                int total = trainReservation.getTotalTickets();
                responseJson = String.format(
                    "{\"success\":%b,\"passenger\":\"%s\",\"available\":%d,\"total\":%d,\"synchronized\":true}",
                    success, escapeJson(passenger), available, total
                );
            }

            byte[] responseBytes = responseJson.getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, responseBytes.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(responseBytes);
            }
        }

        private String escapeJson(String s) {
            if (s == null) return "";
            return s.replace("\"", "\\\"").replace("\n", " ");
        }

        private Map<String, String> parseQueryParams(String query) {
            Map<String, String> map = new HashMap<>();
            if (query == null || query.isEmpty()) return map;

            String[] pairs = query.split("&");
            for (String pair : pairs) {
                int idx = pair.indexOf("=");
                try {
                    String key = idx > 0 ? URLDecoder.decode(pair.substring(0, idx), "UTF-8") : pair;
                    String value = idx > 0 && pair.length() > idx + 1 ? URLDecoder.decode(pair.substring(idx + 1), "UTF-8") : "";
                    map.put(key, value);
                } catch (Exception ignored) {
                }
            }
            return map;
        }
    }

    /**
     * Handler to bridge web UI Collections tab to Java CampusCollectionsManager.
     */
    static class CollectionsApiHandler implements HttpHandler {
        private final com.campusmate.collections.CampusCollectionsManager collectionsManager =
                new com.campusmate.collections.CampusCollectionsManager();

        @Override
        public void handle(HttpExchange exchange) throws IOException {
            exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
            exchange.getResponseHeaders().set("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
            exchange.getResponseHeaders().set("Access-Control-Allow-Headers", "Content-Type");
            exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");

            if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(204, -1);
                return;
            }

            String query = exchange.getRequestURI().getQuery();
            Map<String, String> params = parseQueryParams(query);

            String type = params.getOrDefault("type", "list").toLowerCase();
            String action = params.getOrDefault("action", "get").toLowerCase();
            String value = params.getOrDefault("value", "");

            String responseJson;
            if (type.equals("set")) {
                if (action.equals("add")) {
                    boolean added = collectionsManager.addCourseEnrollmentToSet(value);
                    responseJson = String.format("{\"success\":%b,\"added\":%b,\"size\":%d,\"type\":\"Set\"}", true, added, collectionsManager.getUniqueCourseEnrollments().size());
                } else {
                    responseJson = String.format("{\"success\":true,\"type\":\"Set\",\"size\":%d}", collectionsManager.getUniqueCourseEnrollments().size());
                }
            } else if (type.equals("queue")) {
                if (action.equals("offer")) {
                    collectionsManager.addNotification(value);
                    responseJson = String.format("{\"success\":true,\"type\":\"Queue\",\"size\":%d}", collectionsManager.getNotificationQueue().size());
                } else if (action.equals("poll")) {
                    String processed = collectionsManager.processNextNotification();
                    responseJson = String.format("{\"success\":true,\"type\":\"Queue\",\"processed\":\"%s\",\"size\":%d}", processed != null ? processed : "", collectionsManager.getNotificationQueue().size());
                } else {
                    responseJson = String.format("{\"success\":true,\"type\":\"Queue\",\"size\":%d}", collectionsManager.getNotificationQueue().size());
                }
            } else {
                responseJson = String.format("{\"success\":true,\"type\":\"%s\",\"listCount\":%d}", type, collectionsManager.getStudentList().size());
            }

            byte[] responseBytes = responseJson.getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, responseBytes.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(responseBytes);
            }
        }

        private Map<String, String> parseQueryParams(String query) {
            Map<String, String> map = new HashMap<>();
            if (query == null || query.isEmpty()) return map;

            String[] pairs = query.split("&");
            for (String pair : pairs) {
                int idx = pair.indexOf("=");
                try {
                    String key = idx > 0 ? URLDecoder.decode(pair.substring(0, idx), "UTF-8") : pair;
                    String value = idx > 0 && pair.length() > idx + 1 ? URLDecoder.decode(pair.substring(idx + 1), "UTF-8") : "";
                    map.put(key, value);
                } catch (Exception ignored) {
                }
            }
            return map;
        }
    }

    /**
     * Handler to bridge web UI exception demonstration requests to Java EnrollmentService.
     * Demonstrates try-catch-finally, custom exceptions, and seat count transactional safety.
     */
    static class EnrollmentApiHandler implements HttpHandler {
        private final EnrollmentService enrollmentService;

        public EnrollmentApiHandler(EnrollmentService enrollmentService) {
            this.enrollmentService = enrollmentService;
        }

        @Override
        public void handle(HttpExchange exchange) throws IOException {
            exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
            exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
            exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");
            exchange.getResponseHeaders().add("Content-Type", "application/json; charset=UTF-8");

            if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(204, -1);
                return;
            }

            Map<String, String> params = new HashMap<>();
            String query = exchange.getRequestURI().getQuery();
            if (query != null && !query.isEmpty()) {
                params.putAll(parseQueryParams(query));
            }

            if ("POST".equalsIgnoreCase(exchange.getRequestMethod())) {
                try (InputStreamReader isr = new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8);
                     BufferedReader br = new BufferedReader(isr)) {
                    StringBuilder body = new StringBuilder();
                    String line;
                    while ((line = br.readLine()) != null) {
                        body.append(line);
                    }
                    if (body.length() > 0) {
                        params.putAll(parseQueryParams(body.toString()));
                    }
                }
            }

            String studentId = params.getOrDefault("studentId", "");
            String courseId = params.getOrDefault("courseId", "");

            boolean success = false;
            String exceptionType = "None";
            String message = "";
            int availableSeats = -1;

            // Core Java try-catch-finally execution
            try {
                message = enrollmentService.enrollStudent(studentId, courseId);
                success = true;
            } catch (StudentNotFoundException e) {
                exceptionType = "StudentNotFoundException";
                message = e.getMessage();
            } catch (CourseFullException e) {
                exceptionType = "CourseFullException";
                message = e.getMessage();
            } catch (IllegalArgumentException e) {
                exceptionType = "IllegalArgumentException";
                message = e.getMessage();
            } catch (Exception e) {
                exceptionType = e.getClass().getSimpleName();
                message = e.getMessage();
            } finally {
                // Finally block runs unconditionally for cleanup and seat verification
                Course c = enrollmentService.getCourseCatalog().get(courseId != null ? courseId.trim() : "");
                if (c != null) {
                    availableSeats = c.getAvailableSeats();
                }
            }

            // Escape message quotes for JSON
            String safeMessage = message.replace("\"", "\\\"").replace("\n", " ");

            String responseJson = String.format(
                    "{\"success\":%b,\"exceptionType\":\"%s\",\"message\":\"%s\",\"courseId\":\"%s\",\"availableSeats\":%d,\"finallyExecuted\":true}",
                    success, exceptionType, safeMessage, courseId, availableSeats);

            byte[] responseBytes = responseJson.getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, responseBytes.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(responseBytes);
            }
        }

        private Map<String, String> parseQueryParams(String query) {
            Map<String, String> map = new HashMap<>();
            if (query == null || query.isEmpty()) return map;

            String[] pairs = query.split("&");
            for (String pair : pairs) {
                int idx = pair.indexOf("=");
                try {
                    String key = idx > 0 ? URLDecoder.decode(pair.substring(0, idx), "UTF-8") : pair;
                    String value = idx > 0 && pair.length() > idx + 1 ? URLDecoder.decode(pair.substring(idx + 1), "UTF-8") : "";
                    map.put(key, value);
                } catch (Exception ignored) {
                }
            }
            return map;
        }
    }

    /**
     * Handler to bridge web UI Stream API requests to Java StreamOperations.
     * Demonstrates filter(), map(), sorted(), count(), and forEach().
     */
    static class StreamApiHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
            exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "GET, OPTIONS");
            exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");
            exchange.getResponseHeaders().add("Content-Type", "application/json; charset=UTF-8");

            if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(204, -1);
                return;
            }

            Map<String, String> params = new HashMap<>();
            String query = exchange.getRequestURI().getQuery();
            if (query != null && !query.isEmpty()) {
                params.putAll(parseQueryParams(query));
            }

            String action = params.getOrDefault("action", "default").toLowerCase();
            String responseJson;

            switch (action) {
                case "filter-even": {
                    List<Integer> evens = StreamOperations.filterEvenNumbers(StreamOperations.getDefaultNumbers());
                    responseJson = String.format("{\"success\":true,\"action\":\"filter-even\",\"pipeline\":\"numbers.stream().filter(n -> n %% 2 == 0).collect(toList())\",\"count\":%d,\"numbers\":%s}",
                            evens.size(), evens.toString());
                    break;
                }
                case "map-upper": {
                    List<String> upper = StreamOperations.convertNamesToUppercase(StreamOperations.getDefaultNames());
                    StringBuilder sb = new StringBuilder("[");
                    for (int i = 0; i < upper.size(); i++) {
                        sb.append("\"").append(upper.get(i)).append("\"");
                        if (i < upper.size() - 1) sb.append(",");
                    }
                    sb.append("]");
                    responseJson = String.format("{\"success\":true,\"action\":\"map-upper\",\"pipeline\":\"names.stream().map(String::toUpperCase).collect(toList())\",\"count\":%d,\"names\":%s}",
                            upper.size(), sb.toString());
                    break;
                }
                case "count-a": {
                    long count = StreamOperations.countNamesStartingWithA(StreamOperations.getDefaultNames());
                    responseJson = String.format("{\"success\":true,\"action\":\"count-a\",\"pipeline\":\"names.stream().filter(s -> s.startsWith(\\\"A\\\")).count()\",\"count\":%d}",
                            count);
                    break;
                }
                case "filter-marks": {
                    double minMarks = 85.0;
                    try {
                        if (params.containsKey("minMarks")) {
                            minMarks = Double.parseDouble(params.get("minMarks"));
                        }
                    } catch (Exception ignored) {}
                    List<Student> filtered = StreamOperations.filterStudentsByMarks(StreamOperations.getDefaultStudents(), minMarks);
                    responseJson = formatStudentsJson("filter-marks",
                            String.format("students.stream().filter(s -> s.getMarks() >= %.1f).collect(toList())", minMarks),
                            filtered);
                    break;
                }
                case "sort-marks": {
                    List<Student> sorted = StreamOperations.sortStudentsByMarksDescending(StreamOperations.getDefaultStudents());
                    responseJson = formatStudentsJson("sort-marks",
                            "students.stream().sorted(Comparator.comparingDouble(Student::getMarks).reversed()).collect(toList())",
                            sorted);
                    break;
                }
                case "extract-names": {
                    List<String> names = StreamOperations.extractStudentNames(StreamOperations.getDefaultStudents());
                    StringBuilder sb = new StringBuilder("[");
                    for (int i = 0; i < names.size(); i++) {
                        sb.append("\"").append(names.get(i)).append("\"");
                        if (i < names.size() - 1) sb.append(",");
                    }
                    sb.append("]");
                    responseJson = String.format("{\"success\":true,\"action\":\"extract-names\",\"pipeline\":\"students.stream().map(Student::getName).collect(toList())\",\"count\":%d,\"names\":%s}",
                            names.size(), sb.toString());
                    break;
                }
                default: {
                    List<Student> all = StreamOperations.getDefaultStudents();
                    responseJson = formatStudentsJson("default", "students.stream()", all);
                    break;
                }
            }

            byte[] responseBytes = responseJson.getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, responseBytes.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(responseBytes);
            }
        }

        private String formatStudentsJson(String action, String pipeline, List<Student> students) {
            StringBuilder sb = new StringBuilder();
            sb.append(String.format("{\"success\":true,\"action\":\"%s\",\"pipeline\":\"%s\",\"count\":%d,\"students\":[",
                    action, pipeline.replace("\"", "\\\""), students.size()));
            for (int i = 0; i < students.size(); i++) {
                Student s = students.get(i);
                sb.append(String.format("{\"id\":\"%s\",\"name\":\"%s\",\"dept\":\"%s\",\"marks\":%.1f}",
                        s.getId(), s.getName(), s.getCourseName(), s.getMarks()));
                if (i < students.size() - 1) sb.append(",");
            }
            sb.append("]}");
            return sb.toString();
        }

        private Map<String, String> parseQueryParams(String query) {
            Map<String, String> map = new HashMap<>();
            if (query == null || query.isEmpty()) return map;
            String[] pairs = query.split("&");
            for (String pair : pairs) {
                int idx = pair.indexOf("=");
                try {
                    String key = idx > 0 ? URLDecoder.decode(pair.substring(0, idx), "UTF-8") : pair;
                    String value = idx > 0 && pair.length() > idx + 1 ? URLDecoder.decode(pair.substring(idx + 1), "UTF-8") : "";
                    map.put(key, value);
                } catch (Exception ignored) {}
            }
            return map;
        }
    }

    /**
     * Handler to bridge web UI Resume Processor requests to Java ResumeProcessor.
     * Demonstrates FileReader, FileWriter, BufferedReader, BufferedWriter, space normalization, and output generation.
     */
    static class ResumeApiHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
            exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
            exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");
            exchange.getResponseHeaders().add("Content-Type", "application/json; charset=UTF-8");

            if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(204, -1);
                return;
            }

            Map<String, String> params = new HashMap<>();
            String query = exchange.getRequestURI().getQuery();
            if (query != null && !query.isEmpty()) {
                params.putAll(parseQueryParams(query));
            }

            String postBody = "";
            if ("POST".equalsIgnoreCase(exchange.getRequestMethod())) {
                try (InputStreamReader isr = new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8);
                     BufferedReader br = new BufferedReader(isr)) {
                    StringBuilder body = new StringBuilder();
                    String line;
                    while ((line = br.readLine()) != null) {
                        body.append(line).append("\n");
                    }
                    postBody = body.toString();
                    if (postBody.contains("=")) {
                        params.putAll(parseQueryParams(postBody.trim()));
                    }
                }
            }

            String action = params.getOrDefault("action", "sample").toLowerCase();
            String responseJson;

            try {
                ParsedResume parsed;
                File outputDir = new File("output");

                if ("parse-text".equals(action)) {
                    String rawText = params.getOrDefault("text", postBody);
                    parsed = ResumeProcessor.parseResumeContent(rawText, "Web UI Input");
                    File outFile = ResumeProcessor.writeCleanedResume(parsed, outputDir);
                    parsed.setOutputFilePath(outFile.getPath());
                } else {
                    File sampleFile = new File("data/resumes/sample_resume.txt");
                    parsed = ResumeProcessor.readAndProcessResume(sampleFile);
                    File outFile = ResumeProcessor.writeCleanedResume(parsed, outputDir);
                    parsed.setOutputFilePath(outFile.getPath());
                }

                StringBuilder skillsJson = new StringBuilder("[");
                List<String> skills = parsed.getSkills();
                for (int i = 0; i < skills.size(); i++) {
                    skillsJson.append("\"").append(skills.get(i).replace("\"", "\\\"")).append("\"");
                    if (i < skills.size() - 1) skillsJson.append(",");
                }
                skillsJson.append("]");

                responseJson = String.format(
                        "{\"success\":true,\"candidateName\":\"%s\",\"email\":\"%s\",\"phone\":\"%s\",\"skills\":%s,\"outputFilePath\":\"%s\",\"lines\":%d,\"words\":%d,\"characters\":%d}",
                        parsed.getCandidateName().replace("\"", "\\\""),
                        parsed.getEmail().replace("\"", "\\\""),
                        parsed.getPhone().replace("\"", "\\\""),
                        skillsJson.toString(),
                        parsed.getOutputFilePath() != null ? parsed.getOutputFilePath().replace("\\", "/") : "",
                        parsed.getTotalLines(),
                        parsed.getTotalWords(),
                        parsed.getTotalCharacters());

            } catch (Exception e) {
                responseJson = String.format("{\"success\":false,\"error\":\"%s\"}", e.getMessage().replace("\"", "\\\""));
            }

            byte[] responseBytes = responseJson.getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, responseBytes.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(responseBytes);
            }
        }

        private Map<String, String> parseQueryParams(String query) {
            Map<String, String> map = new HashMap<>();
            if (query == null || query.isEmpty()) return map;
            String[] pairs = query.split("&");
            for (String pair : pairs) {
                int idx = pair.indexOf("=");
                try {
                    String key = idx > 0 ? URLDecoder.decode(pair.substring(0, idx), "UTF-8") : pair;
                    String value = idx > 0 && pair.length() > idx + 1 ? URLDecoder.decode(pair.substring(idx + 1), "UTF-8") : "";
                    map.put(key, value);
                } catch (Exception ignored) {}
            }
            return map;
        }
    }
}
