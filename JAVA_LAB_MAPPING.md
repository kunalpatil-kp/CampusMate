# CampusMate — Java Laboratory Curriculum Mapping

This document provides a comprehensive mapping between each of the **11 Core Java Laboratory Experiments**, their academic objectives, the corresponding Java source classes, key concepts demonstrated, and practical test verification procedures.

---

## 📋 Comprehensive Laboratory Experiment Matrix

| Exp # | Experiment Title | Primary Java Classes | Key Java Concepts Demonstrated | Viva-Voce Demonstration Highlights |
| :---: | :--- | :--- | :--- | :--- |
| **1** | **Classes and Objects** | [`Student.java`](file:///c:/Users/kunal%20patil/OneDrive/Desktop/JavaProject/src/com/campusmate/students/Student.java)<br>[`Book.java`](file:///c:/Users/kunal%20patil/OneDrive/Desktop/JavaProject/src/com/campusmate/model/Book.java)<br>[`Account.java`](file:///c:/Users/kunal%20patil/OneDrive/Desktop/JavaProject/src/com/campusmate/model/Account.java) | State encapsulation (`private` fields), public getters/setters, instance methods, object instantiation (`new`) | Creating independent object instances, modifying attributes through setters, invoking `displayDetails()`, `deposit()`, and `withdraw()`. |
| **2** | **Constructors & Unique ID Generation** | [`Course.java`](file:///c:/Users/kunal%20patil/OneDrive/Desktop/JavaProject/src/com/campusmate/courses/Course.java) | Default constructors, parameterized constructors, constructor chaining (`this()`), `static` class variables for auto-increment counters | Proving default initialization, parameterized state assignment, and showing that each new `Course` instance automatically receives a unique ID (`C101`, `C102`, etc.) via a static counter. |
| **3** | **Method Overloading (Compile-Time Polymorphism)** | [`ScientificCalculator.java`](file:///c:/Users/kunal%20patil/OneDrive/Desktop/JavaProject/src/com/campusmate/calculator/ScientificCalculator.java)<br>[`ScientificCalculatorDemo.java`](file:///c:/Users/kunal%20patil/OneDrive/Desktop/JavaProject/src/com/campusmate/calculator/ScientificCalculatorDemo.java) | Overloaded method signatures (`calculate`), differing parameter counts, types, and sequence, compile-time static binding, dimension validation | Demonstrating how Java compiler resolves exact method signature at compile-time: `calculate(int, int, char)` for integer arithmetic, `calculate(double, String)` for trigonometry/logarithms, and `calculate(int[][], int[][])` for 2D matrix addition. |
| **4** | **Inheritance & Runtime Polymorphism** | [`Person.java`](file:///c:/Users/kunal%20patil/OneDrive/Desktop/JavaProject/src/com/campusmate/model/Person.java)<br>[`Student.java`](file:///c:/Users/kunal%20patil/OneDrive/Desktop/JavaProject/src/com/campusmate/students/Student.java)<br>[`Faculty.java`](file:///c:/Users/kunal%20patil/OneDrive/Desktop/JavaProject/src/com/campusmate/model/Faculty.java)<br>[`AdminStaff.java`](file:///c:/Users/kunal%20patil/OneDrive/Desktop/JavaProject/src/com/campusmate/model/AdminStaff.java) | Base class inheritance (`extends`), `super` constructor invocation, method overriding (`@Override`), dynamic method dispatch, polymorphic reference arrays (`Person[]`) | Iterating through an array of `Person` references pointing to `Student`, `Faculty`, and `AdminStaff` instances; invoking overridden `displayDetails()` where the JVM dynamically dispatches to the subclass method at runtime. |
| **5** | **Interfaces & Multiple Implementation** | [`ControllableDevice.java`](file:///c:/Users/kunal%20patil/OneDrive/Desktop/JavaProject/src/com/campusmate/device/ControllableDevice.java)<br>[`InternetEnabled.java`](file:///c:/Users/kunal%20patil/OneDrive/Desktop/JavaProject/src/com/campusmate/device/InternetEnabled.java)<br>[`SmartTV.java`](file:///c:/Users/kunal%20patil/OneDrive/Desktop/JavaProject/src/com/campusmate/device/SmartTV.java)<br>[`SmartFridge.java`](file:///c:/Users/kunal%20patil/OneDrive/Desktop/JavaProject/src/com/campusmate/device/SmartFridge.java)<br>[`SmartAC.java`](file:///c:/Users/kunal%20patil/OneDrive/Desktop/JavaProject/src/com/campusmate/device/SmartAC.java)<br>[`DeviceDemo.java`](file:///c:/Users/kunal%20patil/OneDrive/Desktop/JavaProject/src/com/campusmate/device/DeviceDemo.java) | Pure abstract contracts (`interface`), multiple interface implementation (`implements A, B`), interface references pointing to implementing objects | Calling `powerOn()`, `powerOff()`, `statusReport()`, and `connectWiFi()` through `ControllableDevice` and `InternetEnabled` interface references. Decoupling specification from device implementation. |
| **6** | **Basic Multithreading & Thread Lifecycle** | [`EvenNumberTask.java`](file:///c:/Users/kunal%20patil/OneDrive/Desktop/JavaProject/src/com/campusmate/threading/EvenNumberTask.java)<br>[`OddNumberTask.java`](file:///c:/Users/kunal%20patil/OneDrive/Desktop/JavaProject/src/com/campusmate/threading/OddNumberTask.java)<br>[`ThreadingDemo.java`](file:///c:/Users/kunal%20patil/OneDrive/Desktop/JavaProject/src/com/campusmate/threading/ThreadingDemo.java) | `Runnable` interface, `Thread` instantiation, `start()` vs `run()`, `Thread.sleep()`, interleaved execution, non-deterministic OS thread scheduling | Launching two concurrent threads where one prints even numbers (2, 4, 6...) and the other prints odd numbers (1, 3, 5...). Explaining why console lines interleave and why execution order cannot be artificially guaranteed. |
| **7** | **Thread Synchronization & Race Conditions** | [`TrainReservation.java`](file:///c:/Users/kunal%20patil/OneDrive/Desktop/JavaProject/src/com/campusmate/threading/TrainReservation.java)<br>[`PassengerBookingTask.java`](file:///c:/Users/kunal%20patil/OneDrive/Desktop/JavaProject/src/com/campusmate/threading/PassengerBookingTask.java) | Shared mutable state, critical section, intrinsic monitor lock, `synchronized` methods, check-then-act vulnerability, mutual exclusion | Launching 10 passenger threads concurrently attempting to book from a quota of only 5 tickets. Verifying that exactly 5 bookings succeed, 5 fail cleanly, and remaining seats strictly stop at 0 without overbooking. |
| **8** | **Java Collections Framework** | [`CampusCollectionsManager.java`](file:///c:/Users/kunal%20patil/OneDrive/Desktop/JavaProject/src/com/campusmate/collections/CampusCollectionsManager.java)<br>[`CollectionsDemo.java`](file:///c:/Users/kunal%20patil/OneDrive/Desktop/JavaProject/src/com/campusmate/collections/CollectionsDemo.java) | `List` (`ArrayList`), `Set` (`LinkedHashSet`), `Map` (`HashMap`), `Queue` (`LinkedList` as FIFO), `equals()` & `hashCode()` contract | 1. **List**: Add, search, remove, and iterate students by index.<br>2. **Set**: Enroll in courses while demonstrating duplicate course rejection.<br>3. **Map**: Instant $O(1)$ student record lookup using Student ID as key.<br>4. **Queue**: Process pending notifications in FIFO order via `offer()`, `peek()`, and `poll()`. |
| **9** | **Exception Handling & Custom Exceptions** | [`CourseFullException.java`](file:///c:/Users/kunal%20patil/OneDrive/Desktop/JavaProject/src/com/campusmate/exceptions/CourseFullException.java)<br>[`StudentNotFoundException.java`](file:///c:/Users/kunal%20patil/OneDrive/Desktop/JavaProject/src/com/campusmate/exceptions/StudentNotFoundException.java)<br>[`EnrollmentService.java`](file:///c:/Users/kunal%20patil/OneDrive/Desktop/JavaProject/src/com/campusmate/exceptions/EnrollmentService.java)<br>[`ExceptionHandlingDemo.java`](file:///c:/Users/kunal%20patil/OneDrive/Desktop/JavaProject/src/com/campusmate/exceptions/ExceptionHandlingDemo.java) | `try`, `catch`, `finally`, `throw`, `throws`, custom checked exceptions, input validation (`IllegalArgumentException`), transactional seat safety | 1. Throwing `CourseFullException` when capacity is 0.<br>2. Throwing `StudentNotFoundException` when ID is unregistered.<br>3. Verifying that unsuccessful enrollments never change available seats.<br>4. Proving that `finally` block runs unconditionally for cleanup and seat auditing. |
| **10** | **Standard Java Stream API** | [`StreamOperations.java`](file:///c:/Users/kunal%20patil/OneDrive/Desktop/JavaProject/src/com/campusmate/stream/StreamOperations.java) | Declarative stream pipelines, intermediate operations (`filter()`, `map()`, `sorted()`), terminal operations (`count()`, `forEach()`, `collect()`), lambda expressions (`->`), method references (`::`), immutability | 1. Filter even numbers: `filter(n -> n % 2 == 0)`.<br>2. Map names to uppercase: `map(String::toUpperCase)`.<br>3. Count names starting with 'A': `filter(s -> s.startsWith("A")).count()`.<br>4. Filter students by marks $\ge 85.0$: `filter(s -> s.getMarks() >= 85)`.<br>5. Sort students descending by marks: `sorted(Comparator.comparingDouble(...).reversed())`.<br>6. Extract student names from objects: `map(Student::getName)`. |
| **11** | **Java File Handling & Resume Processing** | [`ResumeProcessor.java`](file:///c:/Users/kunal%20patil/OneDrive/Desktop/JavaProject/src/com/campusmate/file/ResumeProcessor.java)<br>[`sample_resume.txt`](file:///c:/Users/kunal%20patil/OneDrive/Desktop/JavaProject/data/resumes/sample_resume.txt)<br>[`erratic_resume.txt`](file:///c:/Users/kunal%20patil/OneDrive/Desktop/JavaProject/data/resumes/erratic_resume.txt) | Character streams (`FileReader`, `FileWriter`), buffered I/O (`BufferedReader`, `BufferedWriter`), `readLine()`, `newLine()`, try-with-resources, regex extraction, space normalization, disk overwrite prevention | 1. Reading plain text resume (`.txt`) line-by-line.<br>2. Extracting Name, Email, and Technical Skills using regex and dictionary matching.<br>3. Collapsing multiple spaces and tabs into single spaces.<br>4. Writing cleaned profile into separate `output/` directory.<br>5. Verifying that the original resume file is never overwritten.<br>6. Handling `FileNotFoundException` and missing fields gracefully. |

---

## 🛠 Package Architecture & Modular Namespace Design

The codebase adheres strictly to user-defined packages under `com.campusmate.*`:

```text
com.campusmate
├── accounts/      -> Account entity (Exp 1 & Exp 7)
├── calculator/    -> Overloaded ScientificCalculator and interactive demo (Exp 3)
├── collections/   -> CampusCollectionsManager (List, Set, Map, Queue) (Exp 8)
├── courses/       -> Course entity with unique static ID counter (Exp 2 & Exp 7)
├── device/        -> ControllableDevice, InternetEnabled interfaces & appliances (Exp 5)
├── devices/       -> SmartDeviceController appliance coordinator (Exp 7)
├── exceptions/    -> Custom exceptions & transactional EnrollmentService (Exp 9)
├── file/          -> ResumeProcessor character stream file I/O & regex (Exp 11)
├── model/         -> Base Person, Student, Faculty, AdminStaff, Book, Account (Exp 1 & Exp 4)
├── server/        -> Built-in Core Java HttpServer bridging web UI to Java (Exp 1-11)
├── stream/        -> StreamOperations declarative pipelines (Exp 10)
├── students/      -> Primary Student domain class with marks & details (Exp 1, 7, 10)
├── threading/     -> Even/Odd tasks & synchronized TrainReservation (Exp 6 & Exp 7)
└── Main.java      -> Unified test suite runner and console curriculum coordinator
```

---

## 🌐 Web Server & API Endpoint Architecture

CampusMate includes a zero-framework, built-in Core Java HTTP server based on `com.sun.net.httpserver.HttpServer`:

| HTTP Endpoint | Associated Java Handler | Connects Frontend UI To |
| :--- | :--- | :--- |
| `GET /` | `StaticFileHandler` | Serves static `web/index.html`, `web/css/style.css`, and `web/js/app.js` |
| `GET /api/calculate` | `CalculatorApiHandler` | Executes overloaded `ScientificCalculator.calculate()` methods |
| `GET /api/devices` | `DeviceApiHandler` | Invokes `ControllableDevice` and `InternetEnabled` methods on smart appliances |
| `GET /api/reservation` | `ReservationApiHandler` | Launches concurrent passenger threads against `TrainReservation` |
| `GET /api/collections` | `CollectionsApiHandler` | Executes `List`, `Set`, `Map`, and `Queue` operations |
| `GET /api/enroll` | `EnrollmentApiHandler` | Traces `try-catch-finally` flow with `CourseFullException` and `StudentNotFoundException` |
| `GET /api/stream` | `StreamApiHandler` | Runs real Java Stream API pipelines (`filter`, `map`, `sorted`, `count`) |
| `GET /api/resume` | `ResumeApiHandler` | Parses plain text resumes and saves cleaned versions into `output/` |

---

## 🚀 Execution Commands Quick Reference

### 1. Compile Everything:
```powershell
javac -d bin (Get-ChildItem -Recurse -Filter *.java src).FullName
```

### 2. Run Complete Automated Practical Suite (All 11 Experiments):
```powershell
java -cp bin com.campusmate.Main
```

### 3. Launch the Built-in Web Server:
```powershell
java -cp bin com.campusmate.Main --server
```
*Access UI at:* `http://localhost:8080` or open `web/index.html` directly in any browser.

### 4. Run Dedicated Interactive Menus for Individual Experiments:
- **Exp 3 (Calculator):** `java -cp bin com.campusmate.calculator.ScientificCalculatorDemo`
- **Exp 5 (Smart Devices):** `java -cp bin com.campusmate.device.DeviceDemo`
- **Exp 6 & 7 (Threading & Reservation):** `java -cp bin com.campusmate.threading.ThreadingDemo`
- **Exp 8 (Collections):** `java -cp bin com.campusmate.collections.CollectionsDemo`
- **Exp 9 (Exception Handling):** `java -cp bin com.campusmate.exceptions.ExceptionHandlingDemo`
- **Exp 10 (Stream API):** `java -cp bin com.campusmate.stream.StreamOperations`
- **Exp 11 (File Handling):** `java -cp bin com.campusmate.file.ResumeProcessor`
