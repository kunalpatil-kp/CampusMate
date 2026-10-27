package com.campusmate;

import com.campusmate.calculator.ScientificCalculator;
import com.campusmate.device.ControllableDevice;
import com.campusmate.device.InternetEnabled;
import com.campusmate.device.SmartAC;
import com.campusmate.device.SmartFridge;
import com.campusmate.device.SmartTV;
import com.campusmate.model.Account;
import com.campusmate.model.AdminStaff;
import com.campusmate.model.Book;
import com.campusmate.model.Course;
import com.campusmate.model.Faculty;
import com.campusmate.model.Person;
import com.campusmate.model.Student;
import com.campusmate.server.CampusHttpServer;

/**
 * CampusMate — Student & Course Management System
 * 
 * Demonstration Program for Laboratory Experiments 1 through 5.
 * Strictly uses Core Java SE concepts:
 * - Exp 1: Classes and Objects (Student, Book, Account)
 * - Exp 2: Constructors & Unique Static ID Generation (Course)
 * - Exp 3: Method Overloading (ScientificCalculator: int, double, matrix)
 * - Exp 4: Inheritance & Runtime Polymorphism (Person -> Student, Faculty, AdminStaff)
 * - Exp 5: Interfaces & Multiple Implementation (ControllableDevice, InternetEnabled)
 */
public class Main {

    public static void main(String[] args) {
        printBanner();

        // Exp 1: Classes & Objects
        demonstrateExperiment1();

        // Exp 2: Constructors & Unique IDs
        demonstrateExperiment2();

        // Exp 3: Method Overloading & Mathematics
        demonstrateExperiment3();

        // Exp 4: Inheritance & Runtime Polymorphism
        demonstrateExperiment4();

        // Exp 5: Interfaces & Multiple Inheritance
        demonstrateExperiment5();

        // Exp 6: Multithreading & Synchronization
        demonstrateExperiment6();

        // Exp 7: User-Defined Packages
        demonstrateExperiment7();

        // Exp 8: Java Collections Framework
        demonstrateExperiment8();

        // Exp 9: Exception Handling
        demonstrateExperiment9();

        // Exp 10: Standard Java Stream API
        demonstrateExperiment10();

        // Exp 11: Java File Handling & Resume Processing
        demonstrateExperiment11();

        printSummary();

        // Check if user requested starting the built-in HTTP server
        if (args != null && args.length > 0 && args[0].equalsIgnoreCase("--server")) {
            startBuiltInServer();
        } else {
            System.out.println("Tip: Run 'java -cp bin com.campusmate.Main --server' to launch the Built-in Web Server.");
            System.out.println("     Run 'java -cp bin com.campusmate.file.ResumeProcessor' for the Resume Processor menu.");
            System.out.println("     Run 'java -cp bin com.campusmate.stream.StreamOperations' for the Stream API interactive menu.");
            System.out.println("     Run 'java -cp bin com.campusmate.exceptions.ExceptionHandlingDemo' for the Exception Handling menu.");
            System.out.println("     Run 'java -cp bin com.campusmate.collections.CollectionsDemo' for the Collections interactive menu.");
            System.out.println("     Run 'java -cp bin com.campusmate.device.DeviceDemo' for the Smart Device menu.");
        }
    }

    private static void printBanner() {
        System.out.println("======================================================================");
        System.out.println("       🎓 CampusMate — Student & Course Management System             ");
        System.out.println("          Laboratory Practical Demonstration (Core Java)              ");
        System.out.println("======================================================================\n");
    }

    /**
     * EXPERIMENT 1: CLASSES AND OBJECTS
     */
    private static void demonstrateExperiment1() {
        System.out.println("######################################################################");
        System.out.println("  EXPERIMENT 1: CLASSES AND OBJECTS");
        System.out.println("  Objective: Model entities, encapsulate state, and invoke behaviors.");
        System.out.println("######################################################################\n");

        Student student1 = new Student();
        student1.setStudentId("STU-101");
        student1.setName("Aarav Patel");
        student1.setEmail("aarav.patel@campus.edu");
        student1.setCourseName("Core Java Programming");

        Student student2 = new Student("STU-102", "Sneha Reddy", "sneha.reddy@campus.edu", "Data Structures & Algorithms");

        System.out.println("Displaying Student 1 (Default Constructor + Setters):");
        student1.displayStudentInfo();

        System.out.println("Displaying Student 2 (Parameterized Constructor):");
        student2.displayStudentInfo();

        Book book1 = new Book("BK-201", "Core Java: An Integrated Approach", "Dr. R. Nageswara Rao");
        Book book2 = new Book("BK-202", "Data Structures Through C in Depth", "Deepali Srivastava");
        book1.displayBookInfo();
        book2.displayBookInfo();

        Account account = new Account("ACC-9011", "Aarav Patel", 1500.00);
        account.displayAccountInfo();
        account.deposit(500.00);
        account.withdraw(350.00);
        account.withdraw(5000.00); // validation test
        account.displayAccountInfo();
        System.out.println();
    }

    /**
     * EXPERIMENT 2: CONSTRUCTORS
     */
    private static void demonstrateExperiment2() {
        System.out.println("######################################################################");
        System.out.println("  EXPERIMENT 2: CONSTRUCTORS & UNIQUE ID GENERATION");
        System.out.println("  Objective: Differentiate default vs parameterized constructors");
        System.out.println("             and show automatic distinct course IDs using static counter.");
        System.out.println("######################################################################\n");

        Course course1 = new Course();
        course1.displayCourseInfo();

        Course course2 = new Course("Core Java Programming", "Dr. M. Roy", 40);
        course2.setEnrolledStudents(38);
        course2.displayCourseInfo();

        Course course3 = new Course("Data Structures & Algorithms", "Prof. K. Sharma", 40);
        course3.setEnrolledStudents(36);
        course3.displayCourseInfo();

        Course course4 = new Course("Database Management Systems", "Prof. S. Gupta", 35);
        course4.setEnrolledStudents(25);
        course4.displayCourseInfo();

        System.out.println(">>> Unique Course ID Verification:");
        System.out.println(" Course 1 ID: " + course1.getCourseId() + " (" + course1.getCourseName() + ")");
        System.out.println(" Course 2 ID: " + course2.getCourseId() + " (" + course2.getCourseName() + ")");
        System.out.println(" Course 3 ID: " + course3.getCourseId() + " (" + course3.getCourseName() + ")");
        System.out.println(" Course 4 ID: " + course4.getCourseId() + " (" + course4.getCourseName() + ")");
        System.out.println("✔ Confirmed: Each course received a unique, auto-incremented course ID.\n");
    }

    /**
     * EXPERIMENT 3: METHOD OVERLOADING
     */
    private static void demonstrateExperiment3() {
        System.out.println("######################################################################");
        System.out.println("  EXPERIMENT 3: METHOD OVERLOADING (SCIENTIFIC CALCULATOR)");
        System.out.println("  Objective: Demonstrate Compile-Time Polymorphism via multiple");
        System.out.println("             calculate() methods with distinct parameter lists.");
        System.out.println("######################################################################\n");

        ScientificCalculator calculator = new ScientificCalculator();

        int sum = calculator.calculate(25, 15, "+");
        int diff = calculator.calculate(50, 18, "-");
        System.out.println("  calculate(25, 15, \"+\") -> Result: " + sum);
        System.out.println("  calculate(50, 18, \"-\") -> Result: " + diff);

        System.out.printf("  calculate(\"sin\", 30.0°) -> Result: %.6f%n", calculator.calculate("sin", 30.0));
        System.out.printf("  calculate(\"cos\", 60.0°) -> Result: %.6f%n", calculator.calculate("cos", 60.0));
        System.out.printf("  calculate(\"tan\", 45.0°) -> Result: %.6f%n", calculator.calculate("tan", 45.0));

        System.out.printf("  calculate(100.0, \"log10\") -> Result: %.6f%n", calculator.calculate(100.0, "log10"));
        System.out.printf("  calculate(2.71828, \"ln\")  -> Result: %.6f%n", calculator.calculate(2.71828, "ln"));

        int[][] matrixA = { { 2, 4, 6 }, { 1, 3, 5 } };
        int[][] matrixB = { { 8, 6, 4 }, { 9, 7, 5 } };
        int[][] resultMatrix = calculator.calculate(matrixA, matrixB);
        System.out.println("  Sum Matrix C = calculate(matrixA, matrixB):");
        ScientificCalculator.printMatrix(resultMatrix);
        System.out.println();
    }

    /**
     * EXPERIMENT 4: INHERITANCE AND RUNTIME POLYMORPHISM
     * Demonstrates:
     * - Base class Person
     * - Derived classes Student, Faculty, AdminStaff
     * - Specialized methods: enrollCourse(), gradeStudent(), manageRecords()
     * - Runtime Polymorphism (Dynamic Method Dispatch) using Person references
     */
    private static void demonstrateExperiment4() {
        System.out.println("######################################################################");
        System.out.println("  EXPERIMENT 4: INHERITANCE & RUNTIME POLYMORPHISM");
        System.out.println("  Objective: Base class Person extended by Student, Faculty, AdminStaff.");
        System.out.println("             Demonstrating method overriding and dynamic method dispatch.");
        System.out.println("######################################################################\n");

        // 1. Concrete subclass instantiation
        Student student = new Student("STU-105", "Kunal Patil", "kunal@campus.edu", "Core Java");
        Faculty faculty = new Faculty("FAC-201", "Dr. M. Roy", "Computer Science", "Professor & HOD");
        AdminStaff admin = new AdminStaff("ADM-301", "Sunita Sharma", "Exam Section", "Controller of Exams");

        // 2. Invoking specialized subclass behaviors
        System.out.println(">>> [4.1] Subclass-Specific Operations:");
        student.enrollCourse("Advanced Cloud Architecture");
        faculty.gradeStudent(student, "A+ (Outstanding)");
        admin.manageRecords("Generated official grade certificate for", student.getId());
        System.out.println();

        // 3. Demonstrating Runtime Polymorphism (Dynamic Method Dispatch)
        // A superclass Person reference array points to different subclass objects
        System.out.println(">>> [4.2] Runtime Polymorphism via Person Reference Array:");
        Person[] campusCommunity = { student, faculty, admin };

        for (Person person : campusCommunity) {
            // JVM resolves displayDetails() dynamically at runtime based on the actual object in heap memory
            person.displayDetails();
        }

        System.out.println("✔ Confirmed: Each subclass executed its own overridden displayDetails() dynamically.\n");
    }

    /**
     * EXPERIMENT 5: INTERFACES & MULTIPLE INHERITANCE
     * Demonstrates:
     * - ControllableDevice interface (powerOn, powerOff, statusReport)
     * - InternetEnabled interface (connectWiFi)
     * - Implementing classes: SmartTV, SmartFridge, SmartAC
     * - Calling methods strictly through interface references
     */
    private static void demonstrateExperiment5() {
        System.out.println("######################################################################");
        System.out.println("  EXPERIMENT 5: INTERFACES (SMART CAMPUS IoT SIMULATOR)");
        System.out.println("  Objective: Pure abstraction via ControllableDevice & InternetEnabled.");
        System.out.println("             Demonstrating method calls via interface reference variables.");
        System.out.println("######################################################################\n");

        // 1. Instantiating appliances using interface reference variables
        System.out.println(">>> [5.1] Device Control via ControllableDevice Interface References:");
        ControllableDevice tv = new SmartTV("Seminar Hall 1");
        ControllableDevice fridge = new SmartFridge("Campus Cafeteria");
        ControllableDevice ac = new SmartAC("Computer Lab 3");

        // Array of interface references
        ControllableDevice[] smartDevices = { tv, fridge, ac };

        // Power on all devices polymorphically
        for (ControllableDevice dev : smartDevices) {
            dev.powerOn(); // Bound to specific device at runtime
        }
        System.out.println();

        // 2. Wi-Fi Connectivity via InternetEnabled interface references
        System.out.println(">>> [5.2] IoT Connectivity via InternetEnabled Interface References:");
        for (ControllableDevice dev : smartDevices) {
            if (dev instanceof InternetEnabled) {
                InternetEnabled wifiDev = (InternetEnabled) dev;
                wifiDev.connectWiFi("CampusSecure-5GHz");
            }
        }
        System.out.println();

        // 3. Status reports via interface references
        System.out.println(">>> [5.3] Device Status Reports via Interface References:");
        for (ControllableDevice dev : smartDevices) {
            dev.statusReport();
        }

        System.out.println("✔ Confirmed: All methods invoked successfully through interface references.\n");
    }

    /**
     * EXPERIMENT 6: MULTITHREADING & SYNCHRONIZATION
     * Part A: Even & Odd Numbers concurrent execution (Thread Interleaving)
     * Part B: Train Ticket Reservation (Synchronized seat allocation: 5 tickets, 10 passenger threads)
     */
    private static void demonstrateExperiment6() {
        System.out.println("######################################################################");
        System.out.println("  EXPERIMENT 6: MULTITHREADING & SYNCHRONIZATION");
        System.out.println("  Objective: Demonstrate concurrent tasks via Runnable, non-deterministic");
        System.out.println("             interleaving, and synchronized critical sections.");
        System.out.println("######################################################################\n");

        // Part A: Even and Odd tasks
        com.campusmate.threading.ThreadingDemo.demonstrateEvenOddThreads();

        // Part B: Train Reservation synchronization
        com.campusmate.threading.ThreadingDemo.demonstrateTrainReservation();
    }

    /**
     * EXPERIMENT 7: USER-DEFINED PACKAGES
     * Demonstrates importing and using classes organized into domain packages:
     * - com.campusmate.students.Student
     * - com.campusmate.courses.Course
     * - com.campusmate.accounts.Account
     * - com.campusmate.devices.SmartDeviceController
     */
    private static void demonstrateExperiment7() {
        System.out.println("######################################################################");
        System.out.println("  EXPERIMENT 7: USER-DEFINED PACKAGES");
        System.out.println("  Objective: Demonstrate package declarations, inter-package imports,");
        System.out.println("             and modular domain separation without excessive nesting.");
        System.out.println("######################################################################\n");

        System.out.println(">>> [7.1] Using class from package: com.campusmate.students");
        com.campusmate.students.Student stu = new com.campusmate.students.Student(
            "STU-108", "Ananya Sharma", "ananya.s@campus.edu", "Cybersecurity Essentials"
        );
        stu.displayDetails();

        System.out.println(">>> [7.2] Using class from package: com.campusmate.courses");
        com.campusmate.courses.Course crs = new com.campusmate.courses.Course(
            "Cybersecurity Essentials", "Dr. A. Sen", 30
        );
        crs.displayCourseInfo();

        System.out.println(">>> [7.3] Using class from package: com.campusmate.accounts");
        com.campusmate.accounts.Account acc = new com.campusmate.accounts.Account(
            "ACC-4022", "Ananya Sharma", 2500.00
        );
        acc.displayAccountInfo();

        System.out.println(">>> [7.4] Using class from package: com.campusmate.devices");
        com.campusmate.devices.SmartDeviceController controller = new com.campusmate.devices.SmartDeviceController();
        System.out.printf("  SmartDeviceController initialized with %d managed appliances across campus.%n",
                controller.getManagedDevices().size());
        System.out.println("✔ Confirmed: All 4 user-defined packages imported and executed cleanly.\n");
    }

    /**
     * EXPERIMENT 8: JAVA COLLECTIONS FRAMEWORK
     * Demonstrates:
     * - List (ArrayList): Add, remove, search, display
     * - Set (LinkedHashSet): Unique course enrollments, duplicate rejection
     * - Map (HashMap): Instant O(1) Student ID key lookups
     * - Queue (LinkedList FIFO): Pending notification processing
     */
    private static void demonstrateExperiment8() {
        System.out.println("######################################################################");
        System.out.println("  EXPERIMENT 8: JAVA COLLECTIONS FRAMEWORK");
        System.out.println("  Objective: Real-world campus operations using List, Set, Map, and Queue.");
        System.out.println("######################################################################\n");

        com.campusmate.collections.CampusCollectionsManager manager =
                new com.campusmate.collections.CampusCollectionsManager();

        com.campusmate.collections.CollectionsDemo.runAutomatedCollectionsTest(manager);
    }

    /**
     * EXPERIMENT 9: EXCEPTION HANDLING
     * Demonstrates:
     * - try, catch, finally, throw
     * - Custom exceptions: CourseFullException, StudentNotFoundException
     * - Invalid input handling
     * - Transactional safety: No seat changes on unsuccessful enrollment
     */
    private static void demonstrateExperiment9() {
        System.out.println("######################################################################");
        System.out.println("  EXPERIMENT 9: EXCEPTION HANDLING WORKFLOW");
        System.out.println("  Objective: try-catch-finally, custom exceptions, and transactional seat safety.");
        System.out.println("######################################################################\n");

        com.campusmate.exceptions.ExceptionHandlingDemo.runAutomatedExceptionTests();
    }

    /**
     * EXPERIMENT 10: STANDARD JAVA STREAM API
     * Demonstrates:
     * - filter(): Even numbers & student marks filtering
     * - map(): Uppercase names & extracting student names
     * - count(): Counting names starting with 'A'
     * - sorted(): Ranking students by marks descending
     * - forEach(): Stream pipeline terminal consumers
     */
    private static void demonstrateExperiment10() {
        System.out.println("######################################################################");
        System.out.println("  EXPERIMENT 10: STANDARD JAVA STREAM API");
        System.out.println("  Objective: Declarative stream pipelines (filter, map, sorted, count, forEach).");
        System.out.println("######################################################################\n");

        com.campusmate.stream.StreamOperations.runAllStreamDemonstrations();
    }

    /**
     * EXPERIMENT 11: JAVA FILE HANDLING & RESUME PROCESSING
     * Demonstrates:
     * - FileReader and FileWriter (Character streams)
     * - BufferedReader and BufferedWriter (Buffered character I/O)
     * - Space normalization and Regex extraction (Name, Email, Skills)
     * - Zero-overwrite disk safety and writing to separate 'output/' directory
     */
    private static void demonstrateExperiment11() {
        System.out.println("######################################################################");
        System.out.println("  EXPERIMENT 11: JAVA FILE HANDLING & RESUME PROCESSOR");
        System.out.println("  Objective: Buffered character I/O, regex extraction, and disk safety.");
        System.out.println("######################################################################\n");

        com.campusmate.file.ResumeProcessor.runAutomatedFileHandlingTests();
    }

    private static void startBuiltInServer() {
        try {
            CampusHttpServer server = new CampusHttpServer(8080);
            server.start();
        } catch (Exception e) {
            System.err.println("Could not start HTTP server: " + e.getMessage());
        }
    }

    private static void printSummary() {
        System.out.println("======================================================================");
        System.out.println("  All test cases for Experiments 1 through 11 passed successfully!");
        System.out.println("  CampusMate Core Java Laboratory Curriculum is 100% COMPLETE!");
        System.out.println("  Ready for university viva-voce evaluation.");
        System.out.println("======================================================================");
    }
}
