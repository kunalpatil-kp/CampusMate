package com.campusmate.collections;

import com.campusmate.students.Student;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/**
 * Experiment 8: Java Collections Framework
 * 
 * Implements and manages the 4 fundamental Java Collections:
 * 1. List (ArrayList)   : Ordered collection of student records with indexed access.
 * 2. Set (LinkedHashSet): Unordered/ordered collection guaranteeing NO DUPLICATES for course enrollments.
 * 3. Map (HashMap)      : Key-Value pairs mapping Student ID -> Student profile for instant O(1) lookups.
 * 4. Queue (LinkedList) : First-In-First-Out (FIFO) queue for campus notifications and helpdesk tickets.
 */
public class CampusCollectionsManager {

    // 1. List: Ordered collection allowing duplicates
    private final List<Student> studentList = new ArrayList<>();

    // 2. Set: Strictly unique elements, rejects duplicates
    private final Set<String> uniqueCourseEnrollments = new LinkedHashSet<>();

    // 3. Map: Key -> Value pairing (Student ID -> Student)
    private final Map<String, Student> studentMap = new HashMap<>();

    // 4. Queue: FIFO message/ticket processing
    private final Queue<String> notificationQueue = new LinkedList<>();

    public CampusCollectionsManager() {
        initSampleData();
    }

    private void initSampleData() {
        // Initial sample students
        Student s1 = new Student("STU-101", "Aarav Patel", "aarav.p@campus.edu", "CS102 - Java Programming");
        Student s2 = new Student("STU-102", "Sneha Reddy", "sneha.r@campus.edu", "CS101 - Data Structures");
        Student s3 = new Student("STU-103", "Rohan Deshmukh", "rohan.d@campus.edu", "AI201 - Artificial Intelligence");

        // Add to List
        studentList.add(s1);
        studentList.add(s2);
        studentList.add(s3);

        // Add to Map
        studentMap.put(s1.getId(), s1);
        studentMap.put(s2.getId(), s2);
        studentMap.put(s3.getId(), s3);

        // Add to Set
        uniqueCourseEnrollments.add("CS101 - Data Structures");
        uniqueCourseEnrollments.add("CS102 - Java Programming");
        uniqueCourseEnrollments.add("AI201 - Artificial Intelligence");

        // Add to Queue
        notificationQueue.offer("Notice #1: Semester registration ends on Friday.");
        notificationQueue.offer("Notice #2: Java practical exam scheduled in Lab 2.");
        notificationQueue.offer("Notice #3: Library clearance required for hall tickets.");
    }

    // =========================================================================
    // 1. LIST OPERATIONS (ArrayList<Student>)
    // =========================================================================

    /**
     * Adds a student to the ordered ArrayList.
     */
    public void addStudentToList(Student student) {
        if (student == null) return;
        studentList.add(student);
        System.out.printf("  [List.add()] Appended '%s' at index [%d]. Current List size: %d%n",
                student.getName(), studentList.size() - 1, studentList.size());
    }

    /**
     * Removes a student from the ArrayList by ID.
     */
    public boolean removeStudentFromList(String studentId) {
        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).getId().equalsIgnoreCase(studentId)) {
                Student removed = studentList.remove(i);
                System.out.printf("  [List.remove()] Removed '%s' from index [%d]. Remaining size: %d%n",
                        removed.getName(), i, studentList.size());
                return true;
            }
        }
        System.out.printf("  [List.remove()] Student ID '%s' not found in List.%n", studentId);
        return false;
    }

    /**
     * Searches for students by full name (case-insensitive partial match).
     */
    public List<Student> searchStudentsInList(String nameQuery) {
        List<Student> results = new ArrayList<>();
        for (Student s : studentList) {
            if (s.getName().toLowerCase().contains(nameQuery.toLowerCase())) {
                results.add(s);
            }
        }
        return results;
    }

    /**
     * Displays all student records in the List with their 0-based indices.
     */
    public void displayAllStudentsInList() {
        System.out.println("----------------------------------------------------------------------");
        System.out.printf("  STUDENT LIST (java.util.ArrayList) — Total Records: %d%n", studentList.size());
        System.out.println("----------------------------------------------------------------------");
        if (studentList.isEmpty()) {
            System.out.println("  [List is currently empty]");
            return;
        }
        for (int i = 0; i < studentList.size(); i++) {
            Student s = studentList.get(i);
            System.out.printf("  Index [%d] -> ID: %-8s | Name: %-16s | Course: %s%n",
                    i, s.getId(), s.getName(), s.getCourseName());
        }
        System.out.println("----------------------------------------------------------------------\n");
    }

    // =========================================================================
    // 2. SET OPERATIONS (Set<String> - Unique Enrollments)
    // =========================================================================

    /**
     * Attempts to add a course code to the Set.
     * Demonstrates duplicate rejection!
     * 
     * @param courseCode Course code string
     * @return true if added, false if rejected as duplicate
     */
    public boolean addCourseEnrollmentToSet(String courseCode) {
        if (courseCode == null || courseCode.trim().isEmpty()) return false;

        boolean wasAdded = uniqueCourseEnrollments.add(courseCode.trim());
        if (wasAdded) {
            System.out.printf("  [Set.add()] ✔ Added unique course: '%s'. Current Set size: %d%n",
                    courseCode, uniqueCourseEnrollments.size());
        } else {
            System.out.printf("  [Set.add()] ⚠️ DUPLICATE REJECTED! '%s' already exists in Set!%n", courseCode);
        }
        return wasAdded;
    }

    /**
     * Removes a course from the Set.
     */
    public boolean removeCourseFromSet(String courseCode) {
        boolean removed = uniqueCourseEnrollments.remove(courseCode);
        if (removed) {
            System.out.printf("  [Set.remove()] Removed '%s' from unique course enrollments.%n", courseCode);
        } else {
            System.out.printf("  [Set.remove()] Course '%s' not present in Set.%n", courseCode);
        }
        return removed;
    }

    /**
     * Displays all unique course codes in the Set.
     */
    public void displayUniqueEnrollmentsSet() {
        System.out.println("----------------------------------------------------------------------");
        System.out.printf("  UNIQUE COURSE ENROLLMENTS (java.util.Set) — Size: %d%n", uniqueCourseEnrollments.size());
        System.out.println("----------------------------------------------------------------------");
        int count = 1;
        for (String course : uniqueCourseEnrollments) {
            System.out.printf("  Item #%d: %s%n", count++, course);
        }
        System.out.println("----------------------------------------------------------------------\n");
    }

    // =========================================================================
    // 3. MAP OPERATIONS (HashMap<String, Student>)
    // =========================================================================

    /**
     * Stores a student record with the student ID as the key.
     */
    public void putStudentInMap(Student student) {
        if (student == null) return;
        boolean keyExisted = studentMap.containsKey(student.getId());
        studentMap.put(student.getId(), student);

        if (keyExisted) {
            System.out.printf("  [Map.put()] Updated existing key '%s' with new student details.%n", student.getId());
        } else {
            System.out.printf("  [Map.put()] Stored new key '%s' -> %s. Total Map size: %d%n",
                    student.getId(), student.getName(), studentMap.size());
        }
    }

    /**
     * Performs an instant O(1) key lookup for a student by ID.
     */
    public Student searchStudentInMap(String studentId) {
        Student s = studentMap.get(studentId);
        if (s != null) {
            System.out.printf("  [Map.get(\"%s\")] Instant O(1) Match: %s (%s)%n",
                    studentId, s.getName(), s.getCourseName());
        } else {
            System.out.printf("  [Map.get(\"%s\")] Key not found in Map.%n", studentId);
        }
        return s;
    }

    /**
     * Removes a student entry from the Map by key.
     */
    public boolean removeStudentFromMap(String studentId) {
        Student removed = studentMap.remove(studentId);
        if (removed != null) {
            System.out.printf("  [Map.remove()] Removed entry for key '%s' (%s).%n", studentId, removed.getName());
            return true;
        } else {
            System.out.printf("  [Map.remove()] No entry exists for key '%s'.%n", studentId);
            return false;
        }
    }

    /**
     * Displays all entries in the HashMap.
     */
    public void displayStudentMap() {
        System.out.println("----------------------------------------------------------------------");
        System.out.printf("  STUDENT DIRECTORY MAP (java.util.HashMap) — Total Entries: %d%n", studentMap.size());
        System.out.println("----------------------------------------------------------------------");
        for (Map.Entry<String, Student> entry : studentMap.entrySet()) {
            Student s = entry.getValue();
            System.out.printf("  Key: %-8s => Student: %-16s | Email: %s%n",
                    entry.getKey(), s.getName(), s.getEmail());
        }
        System.out.println("----------------------------------------------------------------------\n");
    }

    // =========================================================================
    // 4. QUEUE OPERATIONS (Queue<String> - FIFO Notifications)
    // =========================================================================

    /**
     * Enqueues a notification message at the rear of the FIFO Queue.
     */
    public void addNotification(String message) {
        if (message == null || message.trim().isEmpty()) return;
        notificationQueue.offer(message.trim());
        System.out.printf("  [Queue.offer()] Added notification at rear. Queue size: %d%n", notificationQueue.size());
    }

    /**
     * Dequeues and returns the message at the front of the FIFO Queue.
     */
    public String processNextNotification() {
        String msg = notificationQueue.poll(); // FIFO extraction
        if (msg != null) {
            System.out.printf("  [Queue.poll()] Processed FRONT notification: \"%s\". Remaining in queue: %d%n",
                    msg, notificationQueue.size());
        } else {
            System.out.println("  [Queue.poll()] Queue is empty! No notifications to process.");
        }
        return msg;
    }

    /**
     * Inspects the front message of the Queue without removing it.
     */
    public String peekNotification() {
        String front = notificationQueue.peek();
        if (front != null) {
            System.out.printf("  [Queue.peek()] Front message is: \"%s\"%n", front);
        } else {
            System.out.println("  [Queue.peek()] Queue is empty.");
        }
        return front;
    }

    /**
     * Displays all pending messages currently in the FIFO Queue.
     */
    public void displayNotificationQueue() {
        System.out.println("----------------------------------------------------------------------");
        System.out.printf("  NOTIFICATION QUEUE (java.util.LinkedList as FIFO) — Pending: %d%n", notificationQueue.size());
        System.out.println("----------------------------------------------------------------------");
        if (notificationQueue.isEmpty()) {
            System.out.println("  [Queue is empty — all messages processed]");
            return;
        }
        int pos = 1;
        for (String msg : notificationQueue) {
            System.out.printf("  %s %s%n", (pos == 1 ? "👉 [FRONT]" : "   [#" + pos + "] "), msg);
            pos++;
        }
        System.out.println("----------------------------------------------------------------------\n");
    }

    // --- Direct Getters for UI and Server Integration ---

    public List<Student> getStudentList() {
        return studentList;
    }

    public Set<String> getUniqueCourseEnrollments() {
        return uniqueCourseEnrollments;
    }

    public Map<String, Student> getStudentMap() {
        return studentMap;
    }

    public Queue<String> getNotificationQueue() {
        return notificationQueue;
    }
}
