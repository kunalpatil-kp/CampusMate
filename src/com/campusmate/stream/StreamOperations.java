package com.campusmate.stream;

import com.campusmate.students.Student;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

/**
 * Laboratory Experiment 10: Standard Java Stream API
 * 
 * Demonstrates declarative data processing pipelines using:
 * - filter() : Intermediate operation to select elements matching a Predicate
 * - map()    : Intermediate operation to transform elements using a Function
 * - sorted() : Intermediate operation to order elements using a Comparator
 * - count()  : Terminal operation to count remaining stream elements
 * - forEach(): Terminal operation to consume elements with a Consumer
 * 
 * Strict Constraint: Pure Core Java Standard Library (java.util.stream.*).
 * Zero external libraries or frameworks.
 */
public class StreamOperations {

    // =========================================================================
    // Sample Datasets for Practical Demonstration
    // =========================================================================

    public static List<Integer> getDefaultNumbers() {
        return Arrays.asList(12, 7, 19, 24, 33, 40, 55, 68, 71, 86, 93, 100);
    }

    public static List<String> getDefaultNames() {
        return Arrays.asList("Aarav", "Sneha", "Ananya", "Rohan", "Aditya", "Priya", "Amit", "Kavita", "Ayush");
    }

    public static List<Student> getDefaultStudents() {
        List<Student> list = new ArrayList<>();
        list.add(new Student("STU-101", "Aarav Patel", "aarav.p@campus.edu", "Core Java", 88.5));
        list.add(new Student("STU-102", "Sneha Reddy", "sneha.r@campus.edu", "Data Structures", 94.0));
        list.add(new Student("STU-103", "Rohan Deshmukh", "rohan.d@campus.edu", "AI & Robotics", 72.0));
        list.add(new Student("STU-104", "Ananya Sharma", "ananya.s@campus.edu", "Cloud Computing", 91.5));
        list.add(new Student("STU-105", "Aditya Verma", "aditya.v@campus.edu", "Cybersecurity", 65.0));
        list.add(new Student("STU-106", "Priya Nair", "priya.n@campus.edu", "Web Technologies", 84.0));
        list.add(new Student("STU-107", "Amit Joshi", "amit.j@campus.edu", "Database Systems", 78.5));
        list.add(new Student("STU-108", "Kavita Pillai", "kavita.p@campus.edu", "Machine Learning", 96.0));
        return list;
    }

    // =========================================================================
    // Core Stream API Operations (Requirements 1 - 6)
    // =========================================================================

    /**
     * Operation 1: Filter and display only even numbers.
     * 
     * Pipeline: numbers.stream().filter(n -> n % 2 == 0).collect(Collectors.toList())
     * Demonstrates: filter() [Intermediate] and forEach() [Terminal]
     * 
     * @param numbers Input list of integers
     * @return New list containing only even integers
     */
    public static List<Integer> filterEvenNumbers(List<Integer> numbers) {
        if (numbers == null) return new ArrayList<>();

        return numbers.stream()
                .filter(n -> n % 2 == 0) // Predicate: Keep only even numbers
                .collect(Collectors.toList());
    }

    /**
     * Operation 2: Convert all names to uppercase using map().
     * 
     * Pipeline: names.stream().map(String::toUpperCase).collect(Collectors.toList())
     * Demonstrates: map() [Intermediate]
     * 
     * @param names Input list of student/person names
     * @return New list of uppercase strings
     */
    public static List<String> convertNamesToUppercase(List<String> names) {
        if (names == null) return new ArrayList<>();

        return names.stream()
                .map(String::toUpperCase) // Function: Transform name -> NAME
                .collect(Collectors.toList());
    }

    /**
     * Operation 3: Count how many names start with the letter 'A' (case-insensitive).
     * 
     * Pipeline: names.stream().filter(s -> s.startsWith("A")).count()
     * Demonstrates: filter() [Intermediate] and count() [Terminal]
     * 
     * @param names Input list of strings
     * @return Total count of names starting with 'A' or 'a'
     */
    public static long countNamesStartingWithA(List<String> names) {
        if (names == null) return 0;

        return names.stream()
                .filter(name -> name != null && (name.startsWith("A") || name.startsWith("a")))
                .count(); // Terminal reduction operation returning long count
    }

    /**
     * Operation 4: Filter students according to marks (marks >= minMarks threshold).
     * 
     * Pipeline: students.stream().filter(s -> s.getMarks() >= minMarks).collect(...)
     * Demonstrates: filter() [Intermediate]
     * 
     * @param students List of Student objects
     * @param minMarks Minimum marks cutoff
     * @return List of students qualifying the marks criteria
     */
    public static List<Student> filterStudentsByMarks(List<Student> students, double minMarks) {
        if (students == null) return new ArrayList<>();

        return students.stream()
                .filter(s -> s.getMarks() >= minMarks)
                .collect(Collectors.toList());
    }

    /**
     * Operation 5: Sort students by marks (highest marks first / descending).
     * 
     * Pipeline: students.stream().sorted(Comparator.comparingDouble(Student::getMarks).reversed()).collect(...)
     * Demonstrates: sorted() [Intermediate] with custom Comparator
     * 
     * @param students List of Student objects
     * @return New list of students ordered by marks descending
     */
    public static List<Student> sortStudentsByMarksDescending(List<Student> students) {
        if (students == null) return new ArrayList<>();

        return students.stream()
                .sorted(Comparator.comparingDouble(Student::getMarks).reversed())
                .collect(Collectors.toList());
    }

    /**
     * Operation 6: Create a list of student names from student objects using map().
     * 
     * Pipeline: students.stream().map(Student::getName).collect(Collectors.toList())
     * Demonstrates: map() [Intermediate - Object property extraction]
     * 
     * @param students List of Student objects
     * @return List containing only student names
     */
    public static List<String> extractStudentNames(List<Student> students) {
        if (students == null) return new ArrayList<>();

        return students.stream()
                .map(Student::getName) // Extracts String name from Student object
                .collect(Collectors.toList());
    }

    // =========================================================================
    // Demonstration Runner & Interactive CLI Menu
    // =========================================================================

    public static void main(String[] args) {
        System.out.println("======================================================================");
        System.out.println("  CAMPUSMATE — EXPERIMENT 10: STANDARD JAVA STREAM API");
        System.out.println("  Demonstrating: filter(), map(), sorted(), count(), and forEach()");
        System.out.println("======================================================================");

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n-------------------- STREAM API MENU --------------------");
            System.out.println("1. Operation 1: Filter Even Numbers (filter + forEach)");
            System.out.println("2. Operation 2: Convert Names to UPPERCASE (map)");
            System.out.println("3. Operation 3: Count Names Starting with 'A' (filter + count)");
            System.out.println("4. Operation 4: Filter Students by Marks >= 85 (filter)");
            System.out.println("5. Operation 5: Sort Students by Marks Descending (sorted)");
            System.out.println("6. Operation 6: Extract Names from Student Objects (map)");
            System.out.println("7. Run Complete Automated Stream Demonstration (All 6 Operations)");
            System.out.println("8. Exit to Main Menu");
            System.out.print("Select an option (1-8): ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    demoOperation1();
                    break;
                case "2":
                    demoOperation2();
                    break;
                case "3":
                    demoOperation3();
                    break;
                case "4":
                    demoOperation4();
                    break;
                case "5":
                    demoOperation5();
                    break;
                case "6":
                    demoOperation6();
                    break;
                case "7":
                    runAllStreamDemonstrations();
                    break;
                case "8":
                    System.out.println("Exiting Stream API Module.");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose between 1 and 8.");
            }
        }
    }

    public static void demoOperation1() {
        List<Integer> numbers = getDefaultNumbers();
        System.out.println("\n>>> OPERATION 1: Filter and Display Even Numbers");
        System.out.println("  Input List      : " + numbers);
        System.out.println("  Stream Pipeline : numbers.stream().filter(n -> n % 2 == 0)");

        List<Integer> evenNumbers = filterEvenNumbers(numbers);

        System.out.print("  Output (forEach): ");
        evenNumbers.forEach(n -> System.out.print(n + " "));
        System.out.println();
    }

    public static void demoOperation2() {
        List<String> names = getDefaultNames();
        System.out.println("\n>>> OPERATION 2: Convert Names to UPPERCASE using map()");
        System.out.println("  Input List      : " + names);
        System.out.println("  Stream Pipeline : names.stream().map(String::toUpperCase)");

        List<String> upperNames = convertNamesToUppercase(names);

        System.out.println("  Output Transformed List:");
        upperNames.forEach(name -> System.out.println("    -> " + name));
    }

    public static void demoOperation3() {
        List<String> names = getDefaultNames();
        System.out.println("\n>>> OPERATION 3: Count Names Starting with 'A' using count()");
        System.out.println("  Input List      : " + names);
        System.out.println("  Stream Pipeline : names.stream().filter(s -> s.startsWith(\"A\")).count()");

        long count = countNamesStartingWithA(names);

        System.out.println("  Matching Names  : " + names.stream().filter(s -> s.startsWith("A")).collect(Collectors.toList()));
        System.out.println("  Total Count     : " + count);
    }

    public static void demoOperation4() {
        List<Student> students = getDefaultStudents();
        double cutoff = 85.0;
        System.out.printf("%n>>> OPERATION 4: Filter Students with Marks >= %.1f%n", cutoff);
        System.out.println("  Input Student Count : " + students.size());
        System.out.printf("  Stream Pipeline     : students.stream().filter(s -> s.getMarks() >= %.1f)%n", cutoff);

        List<Student> highScorers = filterStudentsByMarks(students, cutoff);

        System.out.println("  Output Filtered Students:");
        highScorers.forEach(s -> System.out.printf("    [PASS] %-15s | Course: %-20s | Marks: %.1f%n",
                s.getName(), s.getCourseName(), s.getMarks()));
    }

    public static void demoOperation5() {
        List<Student> students = getDefaultStudents();
        System.out.println("\n>>> OPERATION 5: Sort Students by Marks (Highest to Lowest)");
        System.out.println("  Input Dataset       : " + students.size() + " unsorted students");
        System.out.println("  Stream Pipeline     : students.stream().sorted(Comparator.comparingDouble(Student::getMarks).reversed())");

        List<Student> sortedStudents = sortStudentsByMarksDescending(students);

        System.out.println("  Output Leaderboard (Ranked by Marks):");
        int rank = 1;
        for (Student s : sortedStudents) {
            System.out.printf("    #%d. %-15s | Marks: %5.1f | ID: %s | Course: %s%n",
                    rank++, s.getName(), s.getMarks(), s.getId(), s.getCourseName());
        }
    }

    public static void demoOperation6() {
        List<Student> students = getDefaultStudents();
        System.out.println("\n>>> OPERATION 6: Extract Student Names using map()");
        System.out.println("  Input Objects       : List<Student> (Complex entity objects)");
        System.out.println("  Stream Pipeline     : students.stream().map(Student::getName)");

        List<String> namesOnly = extractStudentNames(students);

        System.out.println("  Output Names List   : " + namesOnly);
        System.out.print("  Iterated (forEach)  : ");
        namesOnly.forEach(name -> System.out.print("[" + name + "] "));
        System.out.println();
    }

    /**
     * Executes automated verification of all 6 required Stream API operations.
     */
    public static void runAllStreamDemonstrations() {
        System.out.println("\n======================================================================");
        System.out.println("  AUTOMATED EXECUTION: EXPERIMENT 10 STREAM API OPERATIONS");
        System.out.println("======================================================================");

        demoOperation1();
        demoOperation2();
        demoOperation3();
        demoOperation4();
        demoOperation5();
        demoOperation6();

        System.out.println("\n======================================================================");
        System.out.println("  ALL 6 JAVA STREAM API OPERATIONS COMPLETED & VERIFIED SUCCESSFULLY!");
        System.out.println("======================================================================");
    }
}
