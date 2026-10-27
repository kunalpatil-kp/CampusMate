# CampusMate — Laboratory Experiments & Module Implementation Checklist

This checklist tracks the mapping of 11 standard Core Java laboratory experiments to the modules of **CampusMate: Student & Course Management System**. Designed for college practical examinations, each module demonstrates fundamental Java concepts without external frameworks.

---

## 📋 Comprehensive Experiment-to-Module Mapping

| Exp # | Experiment Title | Project Module | Core Java Concepts Demonstrated | Viva / Exam Discussion Points | Status |
|:---:|:---|:---|:---|:---|:---:|
| **1** | Classes, Objects & Methods | **2. Student Management** | Classes, objects, `private` fields, getters/setters, methods (`Student`, `Book`, `Account`) | State vs. behavior, data hiding, heap vs stack memory | ✅ Completed |
| **2** | Constructors & Unique IDs | **3. Course Management** | Default constructor, parameterized constructor, `static` ID auto-generation (`Course`) | Default vs parameterized, `this` keyword, static counter | ✅ Completed |
| **4** | Inheritance & Polymorphism | **2. Student Management** | Base class `Person`, derived classes (`Student`, `Faculty`, `AdminStaff`), `@Override`, dynamic method dispatch | `super` keyword, method overriding vs. hiding, runtime dynamic dispatch | ✅ Completed |
| **3** | Method Overloading & Math Operations | **4. Scientific Calculator** | Compile-time polymorphism (Method Overloading) by changing parameter count, types, and sequence (`ScientificCalculator`) | Overloading vs. Overriding, compile-time static binding, method signature | ✅ Completed |
| **5** | Interfaces & Multiple Implementation | **5. Smart Device Simulator** | `interface`, `implements`, `ControllableDevice`, `InternetEnabled` implemented by `SmartTV`, `SmartFridge`, `SmartAC` | Interface references, dynamic binding, multiple interface inheritance | ✅ Completed |
| **6** | Basic Multithreading & Thread Lifecycle | **6. Multithreading Demonstration** | `Runnable` interface, `Thread` lifecycle, `Thread.sleep()`, interleaved execution (`EvenNumberTask`, `OddNumberTask`) | Subclassing `Thread` vs `Runnable`, non-deterministic thread scheduling | ✅ Completed |
| **7** | Synchronization & Race Conditions | **7. Train Ticket Reservation** | Shared resources, critical sections, `synchronized` keyword, mutual exclusion, zero overbooking (`TrainReservation`) | Race condition, intrinsic monitor lock, check-then-act vulnerability | ✅ Completed |
| **8** | Java Collections Framework | **8. Collections Demonstration** | `List` (ArrayList), `Set` (LinkedHashSet), `Map` (HashMap), `Queue` (LinkedList FIFO) (`CampusCollectionsManager`) | List vs Set vs Map vs Queue, internal hashing, FIFO ordering | ✅ Completed |
| **9** | Exception Handling & Custom Exceptions | **9. Exception Handling Demonstration** | Checked vs Unchecked exceptions, `try-catch-finally`, `throw`, `throws`, custom exceptions (`StudentNotFoundException`, `CourseFullException`, `EnrollmentService`) | Exception hierarchy (`Throwable` -> `Exception` -> `RuntimeException`), transactional seat safety, guaranteed `finally` execution | ✅ Completed |
| **10** | Java Stream API & Functional Interfaces | **10. Stream API Demonstration** | `filter()`, `map()`, `sorted()`, `count()`, `forEach()`, lambda expressions (`->`) (`StreamOperations`) | Intermediate vs terminal operations, immutability, lazy evaluation, Predicate, Function, Comparator | ✅ Completed |
| **11** | File Handling & Resume Processing | **11. Resume File Processing** | `File`, `FileReader`, `FileWriter`, `BufferedReader`, `BufferedWriter`, regex extraction, whitespace normalization, separate `output/` directory (`ResumeProcessor`) | Character streams vs byte streams, buffered I/O efficiency, zero-overwrite disk safety | ✅ Completed |

---

## 🎯 Detailed Module Breakdown & Requirements

### Module 1: Dashboard (System Overview)
- **Objective:** Provide a central dashboard summarizing total students, enrolled courses, active threads, and lab modules.
- **Java Concepts:** Package declaration (`package com.campusmate;`), application bootstrap in `Main.java`.

### Module 2: Student Management
- **Objective:** Add, view, search, and manage student records (Roll Number, Name, Department, CGPA, Year).
- **Java Concepts:**
  - `class Student` with private attributes.
  - Parameterized & copy constructors.
  - Public getters and setters for encapsulation.
  - Overridden `toString()`, `equals()`, and `hashCode()` methods.

### Module 3: Course Management
- **Objective:** Manage university courses with different grading and credit rules.
- **Java Concepts:**
  - Abstract base class: `Course` (Code, Title, Credits).
  - Child classes: `CoreCourse` (mandatory, fixed seats), `ElectiveCourse` (open choices), `LabCourse` (practical hours).
  - Runtime polymorphism via `calculateFee()` and `displayCourseDetails()`.

### Module 4: Scientific Calculator
- **Objective:** Campus tool for engineering calculations.
- **Java Concepts:**
  - Method overloading with varying signatures:
    - `calculate(int a, int b)`
    - `calculate(double a, double b)`
    - `calculate(double base, int exponent)`
    - `calculate(double[] marksList)` (GPA/average)
    - `calculate(String operation, double angle)` (trig functions)

### Module 5: Smart Device Simulator
- **Objective:** Model campus smart classroom devices (SmartLight, SmartSpeaker, SmartThermostat).
- **Java Concepts:**
  - Interfaces: `Controllable`, `PowerConsumer`, `NetworkEnabled`.
  - Concrete classes implementing multiple interfaces.
  - Interface reference variables pointing to concrete objects.

### Module 6: Multithreading Demonstration
- **Objective:** Visual demonstration of background task execution (data sync, notification dispatcher).
- **Java Concepts:**
  - Worker threads using `implements Runnable`.
  - Timer thread using `extends Thread`.
  - Thread lifecycle logging (`getState()`, `join()`, `sleep()`).

### Module 7: Train Ticket Reservation
- **Objective:** Simulate student travel desk reservation where multiple student threads book limited seats simultaneously.
- **Java Concepts:**
  - Shared resource: `TrainCoach` with limited seats.
  - `synchronized` booking method to prevent double booking.
  - Queue-based waiting list when seats are exhausted.

### Module 8: Collections Demonstration
- **Objective:** Interactive campus directory using core collections.
- **Java Concepts:**
  - `List<Student>` for ordered admission records.
  - `Set<String>` for unique skill sets and course codes.
  - `Map<String, Student>` for instant roll-number lookup.
  - `Queue<String>` for student helpdesk inquiry queue (FIFO).

### Module 9: Exception Handling Demonstration
- **Objective:** Robust error handling throughout student enrollment and booking operations.
- **Java Concepts:**
  - Custom exceptions: `InvalidStudentDataException`, `CourseFullException`, `SeatUnavailableException`.
  - `try-catch-finally` blocks demonstrating cleanup and defensive programming.
  - Propagating exceptions with `throws`.

### Module 10: Stream API Demonstration
- **Objective:** High-performance data querying and analytics on student datasets.
- **Java Concepts:**
  - `filter()`: Find students eligible for honors (CGPA >= 8.5).
  - `map()`: Extract names or compute grade points.
  - `sorted()`: Sort students by merit or name.
  - `collect(Collectors.toList())` / `Collectors.groupingBy()`: Group students by department.
  - `summaryStatistics()`: Compute average, min, and max CGPA.

### Module 11: Resume File Processing
- **Objective:** Process and generate placement resume files for students.
- **Java Concepts:**
  - Writing student profile summary to disk using `BufferedWriter` and `FileWriter`.
  - Reading and parsing resume files using `BufferedReader` and `FileReader`.
  - Directory navigation and file existence validation with `java.io.File`.

---

## 📌 Viva Voce Quick-Reference Guide
1. **Why use interfaces over abstract classes?**
   Interfaces provide multiple inheritance of type and define a strict contract without dictating state, while abstract classes provide shared code/state.
2. **What happens if a method is synchronized?**
   Only one thread can acquire the intrinsic monitor lock on the object at any given time, preventing race conditions.
3. **Difference between `ArrayList` and `LinkedList`?**
   `ArrayList` uses a dynamic contiguous array (fast O(1) random access), while `LinkedList` uses doubly-linked nodes (fast O(1) insertion/deletion at heads/ends, slower random access).
4. **Why are intermediate operations lazy in Stream API?**
   They are not evaluated until a terminal operation (like `collect()` or `forEach()`) is invoked, optimizing pipeline execution.
