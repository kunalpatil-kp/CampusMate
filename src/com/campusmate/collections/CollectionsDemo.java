package com.campusmate.collections;

import com.campusmate.students.Student;

import java.util.List;
import java.util.Scanner;

/**
 * Experiment 8: Collections Demonstration Application
 * 
 * Provides an interactive menu and automated test cases covering:
 * - List:  ArrayList for student records (Add, Remove, Search, Display)
 * - Set:   LinkedHashSet for unique course codes (Duplicate prevention)
 * - Map:   HashMap for Student ID -> Student record (O(1) search)
 * - Queue: LinkedList as FIFO for notification messages (Offer, Poll, Peek)
 */
public class CollectionsDemo {

    public static void main(String[] args) {
        CampusCollectionsManager manager = new CampusCollectionsManager();
        Scanner scanner = new Scanner(System.in);

        System.out.println("======================================================================");
        System.out.println("   📦 EXPERIMENT 8: JAVA COLLECTIONS FRAMEWORK DEMO                   ");
        System.out.println("======================================================================");
        System.out.println("Demonstrating List, Set, Map, and Queue operations.\n");

        boolean running = true;
        while (running) {
            System.out.println("------------------------- COLLECTIONS MENU ---------------------------");
            System.out.println("1. List:  Display All Students in ArrayList");
            System.out.println("2. List:  Add New Student to List");
            System.out.println("3. List:  Search Student by Name in List");
            System.out.println("4. List:  Remove Student from List by ID");
            System.out.println("5. Set:   Display Unique Course Enrollments");
            System.out.println("6. Set:   Add Course (Demonstrates Duplicate Rejection)");
            System.out.println("7. Map:   Display Student Directory HashMap");
            System.out.println("8. Map:   Search Student by ID in O(1) Time");
            System.out.println("9. Queue: Display Pending Notifications (FIFO)");
            System.out.println("10. Queue: Add Notification (Queue.offer)");
            System.out.println("11. Queue: Process Next Notification (Queue.poll - FIFO)");
            System.out.println("12. Run Complete Automated Test Suite (All 4 Collections)");
            System.out.println("13. Exit to Main");
            System.out.println("----------------------------------------------------------------------");
            System.out.print("Select an option (1-13): ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    manager.displayAllStudentsInList();
                    break;

                case "2": {
                    System.out.print("Enter Student ID (e.g. STU-104): ");
                    String id = scanner.nextLine().trim();
                    System.out.print("Enter Student Name: ");
                    String name = scanner.nextLine().trim();
                    System.out.print("Enter Email Address: ");
                    String email = scanner.nextLine().trim();
                    System.out.print("Enter Course Title: ");
                    String course = scanner.nextLine().trim();

                    Student s = new Student(id, name, email, course);
                    manager.addStudentToList(s);
                    manager.putStudentInMap(s);
                    System.out.println("✔ Student added to both List and Map.\n");
                    break;
                }

                case "3": {
                    System.out.print("Enter name to search in List: ");
                    String query = scanner.nextLine().trim();
                    List<Student> results = manager.searchStudentsInList(query);
                    System.out.printf(">> Search Results (%d found):%n", results.size());
                    for (Student s : results) {
                        System.out.println("   - " + s);
                    }
                    System.out.println();
                    break;
                }

                case "4": {
                    System.out.print("Enter Student ID to remove from List: ");
                    String id = scanner.nextLine().trim();
                    manager.removeStudentFromList(id);
                    System.out.println();
                    break;
                }

                case "5":
                    manager.displayUniqueEnrollmentsSet();
                    break;

                case "6": {
                    System.out.print("Enter Course Title/Code to add to Set: ");
                    String code = scanner.nextLine().trim();
                    manager.addCourseEnrollmentToSet(code);
                    System.out.println();
                    break;
                }

                case "7":
                    manager.displayStudentMap();
                    break;

                case "8": {
                    System.out.print("Enter Student ID to lookup in HashMap (O(1)): ");
                    String id = scanner.nextLine().trim();
                    manager.searchStudentInMap(id);
                    System.out.println();
                    break;
                }

                case "9":
                    manager.displayNotificationQueue();
                    break;

                case "10": {
                    System.out.print("Enter notification message text: ");
                    String msg = scanner.nextLine().trim();
                    manager.addNotification(msg);
                    System.out.println();
                    break;
                }

                case "11":
                    manager.processNextNotification();
                    System.out.println();
                    break;

                case "12":
                    runAutomatedCollectionsTest(manager);
                    break;

                case "13":
                    running = false;
                    System.out.println("Exiting Collections menu.\n");
                    break;

                default:
                    System.out.println("Invalid choice. Please select 1-13.\n");
            }
        }
    }

    /**
     * Executes all collection operations in a verified automated batch test.
     */
    public static void runAutomatedCollectionsTest(CampusCollectionsManager manager) {
        System.out.println("\n======================================================================");
        System.out.println("  AUTOMATED COLLECTIONS VERIFICATION TEST (List, Set, Map, Queue)");
        System.out.println("======================================================================");

        // 1. List Demo
        System.out.println("\n>>> [1] LIST DEMONSTRATION (ArrayList):");
        manager.displayAllStudentsInList();

        Student newStudent = new Student("STU-109", "Vikram Rathore", "vikram.r@campus.edu", "Cloud Computing");
        System.out.println("Adding student to List: " + newStudent.getName());
        manager.addStudentToList(newStudent);
        manager.displayAllStudentsInList();

        System.out.println("Searching List for name 'Sneha':");
        List<Student> searchRes = manager.searchStudentsInList("Sneha");
        for (Student s : searchRes) System.out.println("  Found: " + s);

        System.out.println("Removing student 'STU-109' from List:");
        manager.removeStudentFromList("STU-109");

        // 2. Set Demo
        System.out.println("\n>>> [2] SET DEMONSTRATION (Unique Courses & Duplicate Prevention):");
        manager.displayUniqueEnrollmentsSet();

        System.out.println("Attempt 1: Adding unique course 'CY301 - Cybersecurity':");
        manager.addCourseEnrollmentToSet("CY301 - Cybersecurity");

        System.out.println("Attempt 2: Adding duplicate course 'CS102 - Java Programming' (Already in Set):");
        manager.addCourseEnrollmentToSet("CS102 - Java Programming");

        System.out.println("Attempt 3: Adding duplicate course 'CY301 - Cybersecurity' (Already in Set):");
        manager.addCourseEnrollmentToSet("CY301 - Cybersecurity");

        manager.displayUniqueEnrollmentsSet();

        // 3. Map Demo
        System.out.println("\n>>> [3] MAP DEMONSTRATION (HashMap Key-Value Lookups):");
        manager.displayStudentMap();

        System.out.println("Lookup by Key 'STU-102':");
        manager.searchStudentInMap("STU-102");

        System.out.println("Lookup by Non-Existent Key 'STU-999':");
        manager.searchStudentInMap("STU-999");

        // 4. Queue Demo
        System.out.println("\n>>> [4] QUEUE DEMONSTRATION (LinkedList as FIFO):");
        manager.displayNotificationQueue();

        System.out.println("Peeking at front message (without removing):");
        manager.peekNotification();

        System.out.println("Processing (polling) front message (FIFO):");
        manager.processNextNotification();

        System.out.println("Adding new urgent notification to Queue rear:");
        manager.addNotification("URGENT: Campus shuttle bus departs at 5:00 PM.");

        manager.displayNotificationQueue();
        System.out.println("✔ Collections automated demonstration completed successfully!\n");
    }
}
