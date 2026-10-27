# CampusMate — Core Java Viva-Voce Examination Guide

This document contains **55 beginner-friendly viva questions and answers** (5 questions for each of the 11 Core Java laboratory experiments), tailored for practical viva examinations and technical interviews.

---

## 📑 Table of Contents
1. [Experiment 1: Classes and Objects](#experiment-1-classes-and-objects)
2. [Experiment 2: Constructors](#experiment-2-constructors)
3. [Experiment 3: Method Overloading](#experiment-3-method-overloading)
4. [Experiment 4: Inheritance and Polymorphism](#experiment-4-inheritance-and-polymorphism)
5. [Experiment 5: Interfaces](#experiment-5-interfaces)
6. [Experiment 6: Multithreading](#experiment-6-multithreading)
7. [Experiment 7: User-Defined Packages](#experiment-7-user-defined-packages)
8. [Experiment 8: Java Collections Framework](#experiment-8-java-collections-framework)
9. [Experiment 9: Exception Handling](#experiment-9-exception-handling)
10. [Experiment 10: Java Stream API](#experiment-10-java-stream-api)
11. [Experiment 11: File Processing (Java I/O)](#experiment-11-file-processing-java-io)

---

## Experiment 1: Classes and Objects

### Q1. What is the fundamental difference between a Class and an Object in Java?
**Answer:**  
A **Class** is a user-defined blueprint, template, or prototype from which individual objects are created. It does not occupy memory for its instance variables when defined.  
An **Object** is a physical, runtime instance of a class that occupies memory on the heap. In CampusMate, `Student` is the class blueprint, while `student1 = new Student("STU-101", "Aarav Patel", ...)` is a concrete object.

### Q2. What is Encapsulation, and how is it achieved in Java?
**Answer:**  
Encapsulation is the mechanism of wrapping data (variables) and code (methods) together as a single unit while restricting direct outside access.  
It is achieved by:
1. Declaring member variables as `private`.
2. Providing public getter and setter methods to inspect and update the variables safely with validation.

### Q3. What is the purpose of the `new` keyword in Java?
**Answer:**  
The `new` keyword is an operator used to dynamically allocate memory on the heap for an object at runtime. It then invokes the appropriate constructor to initialize the newly created object and returns a reference to that memory location.

### Q4. Can a Java file contain multiple classes?
**Answer:**  
Yes, a single `.java` file can contain multiple classes, but **at most one** class can be declared `public`, and the name of the file must match the name of that public class. Other non-public classes have default (package-private) access.

### Q5. What is the default value of instance variables in Java if they are not explicitly initialized?
**Answer:**  
When an object is created, Java automatically assigns default values to its instance variables:
- `byte`, `short`, `int`, `long` $\rightarrow$ `0`
- `float`, `double` $\rightarrow$ `0.0`
- `boolean` $\rightarrow$ `false`
- `char` $\rightarrow$ `'\u0000'` (null character)
- Reference types (Strings, Objects, Arrays) $\rightarrow$ `null`

---

## Experiment 2: Constructors

### Q6. What is a Constructor, and how does it differ from a regular method?
**Answer:**  
A **Constructor** is a special member block invoked automatically when an object is instantiated with the `new` keyword.  
Differences:
1. A constructor has the **exact same name** as the enclosing class.
2. A constructor has **no return type** (not even `void`).
3. Constructors are not inherited; methods are.

### Q7. What is the difference between a default constructor and a parameterized constructor?
**Answer:**  
- A **default constructor** takes no arguments. If a class defines no constructors at all, the Java compiler automatically supplies a no-arg default constructor that sets fields to their default values.
- A **parameterized constructor** accepts parameters to initialize instance variables with specific values at the moment of object creation (e.g., `new Course("Core Java", "Dr. Roy", 40)`).

### Q8. What happens if you define a parameterized constructor in a class but do not define a no-arg constructor?
**Answer:**  
Once you define *any* constructor explicitly in a class, the compiler **stops providing** the automatic default no-arg constructor. If you still want a no-arg constructor, you must write it manually.

### Q9. What is constructor chaining, and how does the `this()` keyword work?
**Answer:**  
Constructor chaining is the practice of having one constructor call another constructor within the same class to avoid code duplication. It is done using the `this(...)` statement, which **must be the very first line** inside the calling constructor.

### Q10. In CampusMate, how are unique course IDs automatically generated?
**Answer:**  
A `private static int idCounter = 101;` class-level variable is used. Because `static` variables belong to the class rather than individual instances, each time a `Course` constructor runs, it reads and increments the counter (`"C" + idCounter++`), guaranteeing distinct, sequential IDs across all course objects.

---

## Experiment 3: Method Overloading

### Q11. What is Method Overloading, and what type of polymorphism does it represent?
**Answer:**  
Method Overloading occurs when a class has multiple methods with the **exact same name** but **different parameter lists**. It represents **Compile-Time Polymorphism** (or Static Binding), because the Java compiler determines which method to call based on the arguments supplied at compile time.

### Q12. By what criteria can two overloaded methods differ?
**Answer:**  
Overloaded methods must differ in their parameter signatures:
1. Number of parameters (e.g., `calculate(int, int)` vs `calculate(int, int, int)`).
2. Data types of parameters (e.g., `calculate(int, int)` vs `calculate(double, double)`).
3. Sequence of parameter types (e.g., `calculate(int, double)` vs `calculate(double, int)`).

### Q13. Can we overload a method by changing only its return type?
**Answer:**  
**No.** Changing only the return type does not constitute valid method overloading in Java. If two methods in the same class have the same name and identical parameter lists, the compiler throws an error because the calling statement (e.g., `calc.calculate(5, 10);`) is ambiguous.

### Q14. In CampusMate's `ScientificCalculator`, how was method overloading demonstrated?
**Answer:**  
Three overloaded `calculate()` methods were implemented:
1. `calculate(int a, int b, char op)` for integer addition and subtraction.
2. `calculate(double val, String operation)` for single-operand trigonometry (`sin`, `cos`, `tan`) and logarithms (`log`, `ln`).
3. `calculate(int[][] matrixA, int[][] matrixB)` for 2D matrix addition.

### Q15. How does type promotion affect overloaded method resolution in Java?
**Answer:**  
If no exact data type match is found for an argument, Java automatically promotes smaller primitive types to larger types (e.g., `byte` $\rightarrow$ `short` $\rightarrow$ `int` $\rightarrow$ `long` $\rightarrow$ `float` $\rightarrow$ `double`). The compiler selects the most specific method compatible with the promoted type.

---

## Experiment 4: Inheritance and Polymorphism

### Q16. What is Inheritance, and what keyword is used to implement it?
**Answer:**  
Inheritance is the mechanism by which one class (subclass/child) acquires the fields and methods of another class (superclass/parent), promoting code reuse and establishing an "IS-A" relationship. In Java, it is implemented using the **`extends`** keyword.

### Q17. What is Method Overriding?
**Answer:**  
Method Overriding occurs when a subclass provides a specific implementation for a method that is already defined in its superclass. The overriding method must have the **exact same name, return type, and parameter list**. The `@Override` annotation is recommended to catch signature errors at compile time.

### Q18. What is Dynamic Method Dispatch (Runtime Polymorphism)?
**Answer:**  
Dynamic Method Dispatch is the process where a call to an overridden method is resolved at **runtime** rather than compile time. When a superclass reference variable refers to a subclass object, the JVM decides which version of the method to execute based on the **actual type of the object** at runtime, not the reference type.

### Q19. What is the role of the `super` keyword in inheritance?
**Answer:**  
The `super` keyword refers to the immediate parent class. It is used to:
1. Invoke the parent class's constructor (e.g., `super(id, name)`), which must be the first line in the subclass constructor.
2. Call an overridden parent method (e.g., `super.displayDetails()`).
3. Access parent fields hidden by subclass fields.

### Q20. Does Java support multiple inheritance with classes? Why or why not?
**Answer:**  
**No, Java does not support multiple inheritance with classes.** A class cannot extend more than one class. This was intentionally designed to avoid the **"Diamond Problem"**, where ambiguity arises if two parent classes define the same method and the compiler cannot determine which one to inherit. Multiple inheritance in Java is achieved exclusively through **interfaces**.

---

## Experiment 5: Interfaces

### Q21. What is an Interface in Java?
**Answer:**  
An Interface is a reference type in Java that acts as a pure contract or specification. In standard Core Java, an interface contains only constant declarations (`public static final`) and abstract method signatures (`public abstract`). Classes use the **`implements`** keyword to provide concrete code for those methods.

### Q22. How does an Interface differ from an Abstract Class?
**Answer:**  
| Feature | Interface | Abstract Class |
| :--- | :--- | :--- |
| **Inheritance** | A class can implement multiple interfaces (`implements A, B`) | A class can extend only one abstract class (`extends Base`) |
| **Variables** | All variables are implicitly `public static final` | Can have instance variables with any access modifier |
| **Constructors** | Cannot have constructors | Can have constructors |
| **Relationship** | Defines capability ("CAN-DO" contract) | Defines core identity ("IS-A" hierarchy) |

### Q23. Can an interface be instantiated directly with `new`?
**Answer:**  
**No.** Interfaces cannot be instantiated directly (e.g., `new ControllableDevice()` is illegal) because they do not contain concrete method implementations. However, you can declare an interface reference variable that points to an instance of any class implementing that interface:  
`ControllableDevice device = new SmartTV("TV-1");`

### Q24. How did CampusMate demonstrate multiple interface implementation?
**Answer:**  
Smart device classes like `SmartTV`, `SmartFridge`, and `SmartAC` implement two separate interfaces simultaneously:  
`public class SmartTV implements ControllableDevice, InternetEnabled`  
This proves a single class can satisfy multiple behavioral contracts (appliance control and network connectivity).

### Q25. What happens if a class implements an interface but does not implement all its methods?
**Answer:**  
If a concrete class fails to provide an implementation for even a single method declared in an interface, the class **will not compile** unless it is explicitly declared as an **`abstract` class**.

---

## Experiment 6: Multithreading

### Q26. What is Multithreading, and what are its primary advantages?
**Answer:**  
Multithreading is the capability of a CPU or software process to execute multiple threads concurrently. Advantages include:
1. Improved CPU utilization by minimizing idle time.
2. Asynchronous background execution (e.g., keeping UI responsive while tasks run).
3. Concurrent processing of independent operations.

### Q27. What are the two main ways to create a thread in Java? Which is preferred?
**Answer:**  
1. **Extending the `Thread` class** and overriding `run()`.
2. **Implementing the `Runnable` interface** and passing it to a `new Thread(runnable)`.  
**Implementing `Runnable` is preferred** because Java does not support multiple inheritance; implementing `Runnable` leaves your class free to extend other classes.

### Q28. What is the difference between calling `start()` and `run()` on a Thread?
**Answer:**  
- **`start()`**: Allocates a new call stack in OS memory, registers the thread with the thread scheduler, transitions the thread to the `RUNNABLE` state, and invokes the `run()` method on the new thread.
- **`run()`**: Simply executes the method sequentially on the *current* thread without creating a new concurrent execution thread.

### Q29. Why did the Even and Odd threads in CampusMate interleave their outputs?
**Answer:**  
`EvenNumberTask` and `OddNumberTask` execute concurrently. The Operating System thread scheduler switches between threads based on time-slicing and priority. Because thread scheduling is **non-deterministic**, the output lines interleave unpredictably.

### Q30. What does `Thread.sleep()` do, and what exception can it throw?
**Answer:**  
`Thread.sleep(milliseconds)` pauses the execution of the current thread for the specified duration without releasing any locks. It transitions the thread into the `TIMED_WAITING` state and can throw a checked **`InterruptedException`** if another thread interrupts it while sleeping.

---

## Experiment 7: User-Defined Packages

### Q31. What is a Package in Java, and why is it used?
**Answer:**  
A **Package** is a namespace or directory mechanism that groups related classes, interfaces, and sub-packages. Purposes:
1. Prevents naming conflicts (e.g., two classes named `Account` in different packages).
2. Provides access protection (`protected` and package-private).
3. Simplifies software maintenance and modularity.

### Q32. How do you declare a package, and where must the `package` statement be placed?
**Answer:**  
A package is declared using the `package` keyword followed by the package identifier (e.g., `package com.campusmate.students;`). It **must be the very first non-comment line** of the Java source file.

### Q33. What is the difference between `import package.Class;` and `import package.*;`?
**Answer:**  
- `import package.Class;` imports only that specific class.
- `import package.*;` imports all public classes and interfaces within that package on demand. It does not import sub-packages recursively. Neither approach causes a runtime memory penalty; imports are purely compile-time conveniences.

### Q34. What is the default access modifier in Java if none is specified?
**Answer:**  
The default access modifier is **Package-Private** (default access). Members with default access are accessible **only by classes within the same package**. They cannot be accessed by subclasses or classes located in different packages.

### Q35. What package structure was implemented in CampusMate?
**Answer:**  
Domain-driven user packages:
- `com.campusmate.students` (student entities)
- `com.campusmate.courses` (course entities)
- `com.campusmate.accounts` (financial accounts)
- `com.campusmate.devices` (smart device controllers)
- `com.campusmate.threading`, `com.campusmate.exceptions`, `com.campusmate.stream`, `com.campusmate.file`

---

## Experiment 8: Java Collections Framework

### Q36. What is the Java Collections Framework, and what is its root interface?
**Answer:**  
The Java Collections Framework (JCF) is a unified architecture for representing and manipulating collections of data. Its root interface for collections is **`java.util.Collection`** (which extends `Iterable`). Note that `Map` is also part of JCF, but it does not inherit from `Collection` because it models key-value pairs rather than individual elements.

### Q37. What is the core difference between a `List` and a `Set`?
**Answer:**  
- **`List`** (e.g., `ArrayList`): An **ordered** collection that allows **duplicate elements** and supports positional access by integer index (`list.get(0)`).
- **`Set`** (e.g., `LinkedHashSet`): An **unordered or insertion-ordered** collection that **prohibits duplicate elements**. Calling `set.add(duplicate)` returns `false`.

### Q38. How does a `HashMap` store and retrieve key-value pairs?
**Answer:**  
`HashMap` uses a technique called **Hashing**. When `map.put(key, value)` is called, Java invokes `key.hashCode()` to compute a hash value and maps it to a specific bucket index in an internal array. During `map.get(key)`, the same hash code is calculated to find the bucket instantly, achieving average **$O(1)$ constant time lookup**.

### Q39. What is a `Queue`, and what are its FIFO operations?
**Answer:**  
A **`Queue`** is a linear collection designed for holding elements prior to processing in **First-In, First-Out (FIFO)** order. Key methods:
- `offer(e)`: Inserts element at the tail (rear).
- `peek()`: Inspects the element at the head (front) without removing it.
- `poll()`: Retrieves and removes the element at the head.

### Q40. Why is overriding `equals()` and `hashCode()` mandatory when storing custom objects in Sets or as Map keys?
**Answer:**  
`HashSet` and `HashMap` use `hashCode()` to find the storage bucket, and `equals()` to check if an object is identical to an existing element. If not overridden, `Object`'s default implementation uses memory addresses. Two `Student` objects with the exact same ID (`STU-101`) would be treated as distinct objects, breaking duplicate prevention.

---

## Experiment 9: Exception Handling

### Q41. What is the difference between Checked and Unchecked Exceptions in Java?
**Answer:**  
- **Checked Exceptions**: Subclasses of `Exception` (excluding `RuntimeException`). The compiler forces the programmer to handle them using `try-catch` or declare them using `throws` (e.g., `CourseFullException`, `FileNotFoundException`).
- **Unchecked Exceptions**: Subclasses of `RuntimeException` and `Error`. They represent logical programming flaws (e.g., `NullPointerException`, `IllegalArgumentException`) and do not require mandatory handling or declaration.

### Q42. Explain the purpose of `try`, `catch`, and `finally` blocks.
**Answer:**  
- **`try`**: Surrounds risky code that may throw an exception.
- **`catch`**: Intercepts and handles a specific exception type to prevent the program from crashing.
- **`finally`**: A block that **always executes**, regardless of whether an exception was thrown, caught, or not thrown. It is typically used for resource cleanup and auditing.

### Q43. What is the difference between the `throw` and `throws` keywords?
**Answer:**  
- **`throw`**: A keyword used inside a method body to **explicitly instantiate and throw** an exception object (e.g., `throw new CourseFullException(...)`).
- **`throws`**: A keyword used in a **method signature** to declare the exceptions that the method might propagate to its caller (e.g., `public void enroll() throws CourseFullException`).

### Q44. How did CampusMate guarantee transactional seat safety during failed enrollments?
**Answer:**  
In `EnrollmentService.java`, seat availability and student registration are checked *before* modifying state. If a course has 0 available seats, a `CourseFullException` is thrown *before* `enrolledStudents` is incremented. The `finally` block verifies and audits that available seats remained unchanged.

### Q45. Why are custom user-defined exceptions preferred over generic exceptions in enterprise software?
**Answer:**  
Custom exceptions provide domain-specific meaning (e.g., `StudentNotFoundException` vs. generic `Exception`), carry relevant diagnostic metadata (such as searched ID or maximum capacity), and allow callers to write targeted recovery strategies (such as offering waitlists).

---

## Experiment 10: Java Stream API

### Q46. What is the Java Stream API, and how does it differ from a Collection?
**Answer:**  
Introduced in Java 8, a **Stream** is a sequence of elements supporting sequential and parallel aggregate operations in a declarative style.  
Differences:
- A Collection is an in-memory data structure that holds all its values.
- A Stream does not store data; it conveys elements from a source (collection, array, or I/O channel) through a pipeline of computational steps.
- Streams are immutable (they do not alter the underlying collection) and can only be consumed once.

### Q47. What is the difference between Intermediate and Terminal operations in a Stream pipeline?
**Answer:**  
- **Intermediate Operations** (`filter()`, `map()`, `sorted()`): Transform a stream into another stream. They are **lazy**; they do not execute until a terminal operation is invoked.
- **Terminal Operations** (`count()`, `forEach()`, `collect()`): Trigger the processing of the pipeline and return a concrete result (e.g., a primitive, a collection, or `void`).

### Q48. What does `filter()` do, and what functional interface does it accept?
**Answer:**  
The `filter()` method produces a stream containing only the elements that satisfy a given condition. It accepts a **`Predicate<T>`** functional interface, which takes an element and returns a `boolean` (e.g., `n -> n % 2 == 0`).

### Q49. What does `map()` do, and how was it used in CampusMate?
**Answer:**  
The `map()` method transforms each element in a stream by applying a **`Function<T, R>`** to it. In CampusMate, `map()` was used to:
1. Convert student names to UPPERCASE: `names.stream().map(String::toUpperCase)`.
2. Extract names from complex `Student` objects: `students.stream().map(Student::getName)`.

### Q50. What is a Method Reference in Java? Give an example from CampusMate.
**Answer:**  
A Method Reference (using the `::` operator) is a compact, readable syntax to refer to an existing method without executing it. It is shorthand for a lambda expression that simply calls an existing method.  
*Example:* `String::toUpperCase` is equivalent to `s -> s.toUpperCase()`.

---

## Experiment 11: File Processing (Java I/O)

### Q51. What is the difference between Character Streams and Byte Streams in Java?
**Answer:**  
- **Byte Streams** (`FileInputStream`, `FileOutputStream`): Read and write raw binary data 8 bits (1 byte) at a time. Ideal for images, videos, and compiled classes.
- **Character Streams** (`FileReader`, `FileWriter`): Read and write 16-bit Unicode characters. They automatically handle character encoding and text translation, making them the standard choice for text (`.txt`, `.csv`, `.md`) files.

### Q52. Why should we use `BufferedReader` and `BufferedWriter` instead of raw `FileReader` and `FileWriter`?
**Answer:**  
Raw `FileReader` and `FileWriter` issue a physical disk read/write operation for every single character, which is computationally expensive. `BufferedReader` and `BufferedWriter` buffer large chunks (e.g., 8 KB) in RAM, drastically reducing disk I/O. Additionally, `BufferedReader` provides the convenient **`readLine()`** method, and `BufferedWriter` provides **`newLine()`**.

### Q53. How does the `try-with-resources` statement prevent resource leaks in File I/O?
**Answer:**  
Any object that implements `java.lang.AutoCloseable` can be instantiated inside a `try(...)` header. When execution leaves the try block (normally or via exception), Java **automatically invokes `close()`** on the stream, ensuring file locks and system descriptors are released without requiring a verbose `finally` block.

### Q54. How was whitespace normalization implemented in CampusMate's `ResumeProcessor`?
**Answer:**  
It uses regular expressions to collapse multiple consecutive spaces and tabs into a single space and trim margins:  
`input.replaceAll("[ \\t]+", " ").trim()`  
This ensures irregular candidate entries (e.g., `"Candidate   Name:    Kunal    Patil"`) become clean, standard strings (`"Candidate Name: Kunal Patil"`).

### Q55. How does `ResumeProcessor` prevent accidental overwriting of original files?
**Answer:**  
Before writing, it resolves the canonical path of the output file and compares it to the canonical path of the input file:
```java
if (outputFile.getCanonicalPath().equalsIgnoreCase(sourceFile.getCanonicalPath())) {
    throw new SecurityException("Refusing to overwrite original input file!");
}
```
Cleaned files are written with a `"cleaned_"` prefix into a separate, dedicated **`output/`** directory.
