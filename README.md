# CampusMate — Student & Course Management System

A beginner-friendly, modular Core Java mini-project created strictly using **Core Java (JDK 8+) and a lightweight Vanilla Web UI (HTML5, CSS3, JavaScript)**.

---

## 📌 Problem Statement

In academic computer science curricula, students often learn Core Java concepts—such as object-oriented programming, constructors, method overloading, runtime polymorphism, interface abstraction, multithreading, synchronization, user-defined packages, collections, custom exceptions, the Stream API, and file handling—as disconnected, theoretical textbook snippets. Without experiencing how these distinct mechanisms coordinate inside an integrated, real-world application, students struggle to understand their practical purpose and architectural relationships.

**CampusMate** solves this challenge by implementing an all-in-one university management application where every laboratory experiment represents a concrete functional module within a coherent educational platform.

---

## 🎯 Objectives

1. **Curriculum Alignment**: Implement all 11 core university laboratory experiments inside a single cohesive application.
2. **Framework-Free Simplicity**: Use strictly **Pure Core Java** (`java.lang`, `java.util`, `java.io`, `java.util.stream`) with zero external frameworks (no Spring Boot, no JDBC, no Hibernate, no React, no Node.js).
3. **Dual Interface**:
   - High-efficiency **Interactive Terminal Menus** for offline laboratory testing and evaluation.
   - A clean, modern **Vanilla Web Frontend** powered by Java's native `com.sun.net.httpserver.HttpServer`.
4. **Viva-Voce Ready**: Provide clear, self-explanatory code structure that beginner students can confidently present and explain in practical examinations.

---

## ✨ Features Across All 11 Laboratory Modules

| Module # | Feature Name | Real-World Campus Functionality | Java Concepts Demonstrated |
| :---: | :--- | :--- | :--- |
| **1** | **Student & Account Registry** | Manage student admission records and campus fee accounts. | Classes, Objects, Getters/Setters, State Encapsulation |
| **2** | **Course Catalog** | Create courses with automatic, sequential course ID generation (`C101`, `C102`). | Default and Parameterized Constructors, `static` class counter |
| **3** | **Scientific Calculator** | Overloaded calculation engine for integer arithmetic, trigonometry/logarithms, and 2D matrix addition. | Method Overloading (Compile-Time Polymorphism), input validation |
| **4** | **Person Role Hierarchy** | Base `Person` entity specialized into `Student`, `Faculty`, and `AdminStaff`. | Inheritance (`extends`), `super` keyword, Dynamic Method Dispatch (`@Override`) |
| **5** | **Smart Device Simulator** | Control campus IoT appliances (Smart TV, Smart Fridge, Smart AC) and connect them to Wi-Fi. | Multiple Interface Implementation (`ControllableDevice`, `InternetEnabled`) |
| **6** | **Multithreading Showcase** | Interleaved concurrent generation of even and odd numbers. | `Runnable` interface, `Thread` lifecycle, non-deterministic OS scheduling |
| **7** | **Train Ticket Reservation** | Synchronized ticket booking preventing race conditions and overbooking. | Critical Sections, Intrinsic Monitor Locks, `synchronized` mutual exclusion |
| **8** | **Collections Manager** | Campus directory using `List`, unique courses using `Set`, O(1) ID lookup using `Map`, notification processing using `Queue`. | Java Collections Framework (`ArrayList`, `LinkedHashSet`, `HashMap`, `LinkedList` as FIFO) |
| **9** | **Enrollment Exception Defense** | Safe course enrollment throwing `CourseFullException` and `StudentNotFoundException`. | `try`, `catch`, `finally`, `throw`, `throws`, Custom Checked Exceptions, Transactional Seat Safety |
| **10** | **Stream API Analytics** | Declarative student performance analytics, distinction filters, uppercase mapping, and score sorting. | Standard Java Stream API (`filter()`, `map()`, `sorted()`, `count()`, `forEach()`) |
| **11** | **Resume File Processor** | Read plain text resumes (`.txt`), normalize whitespace, extract Name/Email/Skills, and save cleaned profile. | Character Streams (`FileReader`, `FileWriter`), Buffered I/O (`BufferedReader`, `BufferedWriter`), Overwrite Prevention |

---

## ☕ Core Java Concepts Applied

- **Classes, Objects & Encapsulation**: Private fields, accessors, mutators, and object life-cycles.
- **Constructors & Static Members**: Default constructors, parameterized constructors, constructor chaining (`this()`), and static class counters.
- **Polymorphism**:
  - *Compile-Time (Static)*: Method Overloading (`ScientificCalculator.calculate`).
  - *Runtime (Dynamic)*: Dynamic Method Dispatch (`Person.displayDetails` overridden by subclasses).
- **Interfaces**: Decoupling contracts (`ControllableDevice`, `InternetEnabled`) from appliance implementations.
- **Multithreading & Concurrency**: Spawning threads via `Runnable`, thread sleep, interleaved execution.
- **Thread Synchronization**: Protecting shared mutable ticket quotas with `synchronized` methods to prevent race conditions.
- **User-Defined Packages**: Clean separation under `com.campusmate.*` (`students`, `courses`, `accounts`, `devices`, etc.).
- **Java Collections Framework**: `List` (indexed storage), `Set` (duplicate rejection), `Map` (instant key-value lookup), `Queue` (FIFO queue).
- **Exception Handling**: Checked custom exceptions, input sanitization, and guaranteed `finally` execution.
- **Java Stream API**: Functional stream pipelines with lambda expressions (`->`) and method references (`::`).
- **Java File Handling (`java.io`)**: Character stream processing, buffered file reading and writing, zero-overwrite disk safety.

---

## 📁 Project Directory Structure

```text
JavaProject/
├── bin/                                         # Compiled bytecode (.class files)
├── data/
│   └── resumes/
│       ├── sample_resume.txt                    # Standard student resume for testing
│       └── erratic_resume.txt                   # Resume with irregular spacing & missing fields
├── output/                                      # Cleaned generated output files
│   ├── cleaned_sample_resume.txt
│   └── cleaned_erratic_resume.txt
├── src/
│   └── com/
│       └── campusmate/
│           ├── Main.java                        # Entry point (Master test runner & Server launcher)
│           ├── accounts/                        # Package: com.campusmate.accounts
│           │   └── Account.java
│           ├── calculator/                      # Package: com.campusmate.calculator
│           │   ├── ScientificCalculator.java
│           │   └── ScientificCalculatorDemo.java
│           ├── collections/                     # Package: com.campusmate.collections
│           │   ├── CampusCollectionsManager.java
│           │   └── CollectionsDemo.java
│           ├── courses/                         # Package: com.campusmate.courses
│           │   └── Course.java
│           ├── device/                          # Package: com.campusmate.device
│           │   ├── ControllableDevice.java
│           │   ├── InternetEnabled.java
│           │   ├── SmartTV.java
│           │   ├── SmartFridge.java
│           │   ├── SmartAC.java
│           │   └── DeviceDemo.java
│           ├── devices/                         # Package: com.campusmate.devices
│           │   └── SmartDeviceController.java
│           ├── exceptions/                      # Package: com.campusmate.exceptions
│           │   ├── CourseFullException.java
│           │   ├── StudentNotFoundException.java
│           │   ├── EnrollmentService.java
│           │   └── ExceptionHandlingDemo.java
│           ├── file/                            # Package: com.campusmate.file
│           │   └── ResumeProcessor.java
│           ├── model/                           # Package: com.campusmate.model
│           │   ├── Person.java
│           │   ├── Student.java
│           │   ├── Faculty.java
│           │   ├── AdminStaff.java
│           │   ├── Book.java
│           │   ├── Account.java
│           │   └── Course.java
│           ├── server/                          # Package: com.campusmate.server
│           │   └── CampusHttpServer.java
│           ├── stream/                          # Package: com.campusmate.stream
│           │   └── StreamOperations.java
│           ├── students/                        # Package: com.campusmate.students
│           │   └── Student.java
│           └── threading/                       # Package: com.campusmate.threading
│               ├── EvenNumberTask.java
│               ├── OddNumberTask.java
│               ├── TrainReservation.java
│               ├── PassengerBookingTask.java
│               └── ThreadingDemo.java
├── web/                                         # Pure Vanilla Frontend (No React/Node.js)
│   ├── index.html                               # Responsive single-page application
│   ├── css/
│   │   └── style.css                            # Clean CSS design system
│   └── js/
│       └── app.js                               # Interactive frontend logic & API bridge
├── CHECKLIST.md                                 # Laboratory syllabus compliance tracker
├── JAVA_LAB_MAPPING.md                          # Experiment-to-Class reference guide
├── VIVA_QUESTIONS.md                            # 55 viva questions and answers (5 per experiment)
└── README.md                                    # Project documentation
```

---

## 💻 Prerequisites

- **Java Development Kit (JDK)**: Oracle JDK or OpenJDK 8 or higher (Tested on JDK 21 / 26).
- **Operating System**: Windows, macOS, or Linux.
- **Web Browser**: Any modern browser (Chrome, Edge, Firefox, Safari).
- **External Dependencies**: **NONE** (Zero third-party `.jar` files or package managers needed).

---

## ⚡ Commands to Compile and Run

### 1. Compile All Source Files
Open PowerShell or your terminal in the project root directory and run:

```powershell
javac -d bin (Get-ChildItem -Recurse -Filter *.java src).FullName
```
*(On Linux / macOS bash: `javac -d bin $(find src -name "*.java")`)*

---

### 2. Execute the Full Automated Test Suite (Experiments 1–11)
Runs automated demonstrations for all 11 experiments in sequence:

```powershell
java -cp bin com.campusmate.Main
```

---

### 3. Launch the Built-in Web Server & Frontend UI
Starts the native Core Java HTTP server:

```powershell
java -cp bin com.campusmate.Main --server
```

Once started, open your browser and navigate to:
```text
http://localhost:8080
```
*(Alternatively, you can open `web/index.html` directly in your browser without the server).*

---

### 4. Run Interactive Console Demonstrations for Individual Experiments
Each experiment can also be tested independently with interactive menus:

- **Exp 3 (Scientific Calculator):**
  ```powershell
  java -cp bin com.campusmate.calculator.ScientificCalculatorDemo
  ```
- **Exp 5 (Smart Devices):**
  ```powershell
  java -cp bin com.campusmate.device.DeviceDemo
  ```
- **Exp 6 & 7 (Threading & Train Reservation):**
  ```powershell
  java -cp bin com.campusmate.threading.ThreadingDemo
  ```
- **Exp 8 (Collections: List, Set, Map, Queue):**
  ```powershell
  java -cp bin com.campusmate.collections.CollectionsDemo
  ```
- **Exp 9 (Exception Handling & Custom Exceptions):**
  ```powershell
  java -cp bin com.campusmate.exceptions.ExceptionHandlingDemo
  ```
- **Exp 10 (Java Stream API):**
  ```powershell
  java -cp bin com.campusmate.stream.StreamOperations
  ```
- **Exp 11 (Resume File Processing):**
  ```powershell
  java -cp bin com.campusmate.file.ResumeProcessor
  ```

---

## 📊 Sample Inputs and Outputs

### Sample 1: Experiment 7 — Synchronized Train Ticket Reservation
**Scenario:** 10 passenger threads concurrently attempting to book from a quota of 5 available seats.

```text
######################################################################
  PART B: TRAIN TICKET RESERVATION SYNCHRONIZATION
  Setup: 5 Available Tickets | 10 Concurrent Passenger Threads
######################################################################

>>> Starting booking for Campus Superfast (Express-1205) with 5 seats available...

  ✔ [SUCCESS] Aarav Patel    booked 1 ticket! Seat #S1-01 | Remaining: 4
  ✔ [SUCCESS] Ananya Iyer    booked 1 ticket! Seat #S1-02 | Remaining: 3
  ✔ [SUCCESS] Rohan Deshmukh booked 1 ticket! Seat #S1-03 | Remaining: 2
  ✔ [SUCCESS] Varun Kulkarni booked 1 ticket! Seat #S1-04 | Remaining: 1
  ✔ [SUCCESS] Kunal Patil    booked 1 ticket! Seat #S1-05 | Remaining: 0
  ❌ [FAILED]  Pooja Hegde    could NOT book ticket. Train is SOLD OUT!
  ❌ [FAILED]  Sneha Reddy    could NOT book ticket. Train is SOLD OUT!
  ❌ [FAILED]  Kavya Nair     could NOT book ticket. Train is SOLD OUT!
  ❌ [FAILED]  Aditya Verma   could NOT book ticket. Train is SOLD OUT!
  ❌ [FAILED]  Neha Joshi     could NOT book ticket. Train is SOLD OUT!

----------------------------------------------------------------------
Confirmed Bookings : 5
Rejected Requests  : 5
Available Seats    : 0 (Strictly >= 0)
Thread Safety Audit: PASSED (Zero Overbooking)
----------------------------------------------------------------------
```

---

### Sample 2: Experiment 9 — Custom Exception Handling
**Scenario:** Attempting to enroll in a full course (`AI201L`, 0 seats left) and an unregistered student (`STU-404`).

```text
>>> Attempting enrollment: Student [STU-404] -> Course [CS102]
  1. [TRY BLOCK ENTERED] Initiating verification pipeline...
  2. [CATCH BLOCK - StudentNotFoundException]
     ⚠️ Record Lookup Failed: Student ID 'STU-404' was not found in campus records.
  3. [FINALLY BLOCK EXECUTED]
     [Audit & Cleanup] Operation status: ROLLED BACK / UNCHANGED | Course 'CS102' Available Seats: 14
     Notice: Unsuccessful enrollments guaranteed zero seat leakage.

>>> Attempting enrollment: Student [STU-102] -> Course [AI201L]
  1. [TRY BLOCK ENTERED] Initiating verification pipeline...
  2. [CATCH BLOCK - CourseFullException]
     ⚠️ Enrollment Rejected: Course 'Advanced AI Lab Workshop' (AI201L) is FULL (Capacity: 2/2 seats filled).
  3. [FINALLY BLOCK EXECUTED]
     [Audit & Cleanup] Operation status: ROLLED BACK / UNCHANGED | Course 'AI201L' Available Seats: 0
     Notice: Unsuccessful enrollments guaranteed zero seat leakage.
```

---

### Sample 3: Experiment 10 — Java Stream API Operations
**Scenario:** Sorting students by marks descending and filtering even numbers.

```text
>>> OPERATION 1: Filter and Display Even Numbers
  Input List      : [12, 7, 19, 24, 33, 40, 55, 68, 71, 86, 93, 100]
  Stream Pipeline : numbers.stream().filter(n -> n % 2 == 0)
  Output (forEach): 12 24 40 68 86 100 

>>> OPERATION 5: Sort Students by Marks (Highest to Lowest)
  Stream Pipeline : students.stream().sorted(Comparator.comparingDouble(Student::getMarks).reversed())
  Output Leaderboard (Ranked by Marks):
    #1. Kavita Pillai   | Marks:  96.0 | ID: STU-108 | Course: Machine Learning
    #2. Sneha Reddy     | Marks:  94.0 | ID: STU-102 | Course: Data Structures
    #3. Ananya Sharma   | Marks:  91.5 | ID: STU-104 | Course: Cloud Computing
    #4. Aarav Patel     | Marks:  88.5 | ID: STU-101 | Course: Core Java
    #5. Priya Nair      | Marks:  84.0 | ID: STU-106 | Course: Web Technologies
```

---

### Sample 4: Experiment 11 — Resume File Processing
**Scenario:** Ingesting `data/resumes/sample_resume.txt` with irregular whitespace, extracting metadata, and writing to `output/cleaned_sample_resume.txt`.

```text
======================================================================
                   STRUCTURED RESUME PROFILE                          
======================================================================
  Source File       : data\resumes\sample_resume.txt
  Cleaned Output    : output\cleaned_sample_resume.txt
----------------------------------------------------------------------
  👤 Candidate Name : Kunal Patil
  📧 Email Address  : kunal.patil@campus.edu
  📞 Phone Number   : +91 98765 43210
----------------------------------------------------------------------
  🛠  Technical Skills (17 extracted):
     • Core Java
     • Multithreading
     • Collections Framework
     • Stream API
     • File I/O
     • HTML5 / CSS3 / Vanilla JavaScript
----------------------------------------------------------------------
  Metrics: 25 Lines | 108 Words | 1052 Characters
  ✔ SAFETY CHECK: Original file was NEVER overwritten (Size unchanged).
  ✔ Cleaned file written to disk: output\cleaned_sample_resume.txt (2087 bytes)
======================================================================
```

---

## 🎓 Viva-Voce Evaluation Reference

For detailed mappings of each experiment to its theoretical concepts and Java classes, refer to [`JAVA_LAB_MAPPING.md`](JAVA_LAB_MAPPING.md).  
For **55 beginner-friendly viva questions and answers** across all 11 experiments, refer to [`VIVA_QUESTIONS.md`](VIVA_QUESTIONS.md).
