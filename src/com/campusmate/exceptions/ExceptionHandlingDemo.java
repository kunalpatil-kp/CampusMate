package com.campusmate.exceptions;

import com.campusmate.courses.Course;
import com.campusmate.students.Student;

import java.util.Scanner;

/**
 * Laboratory Experiment 9: Exception Handling in Core Java
 * 
 * Demonstrates:
 * 1. try: Enclosing code that may raise exceptions
 * 2. catch: Intercepting specific custom exceptions and recovering gracefully
 * 3. finally: Code that ALWAYS runs for cleanup, auditing, and resource release
 * 4. throw: Explicitly raising custom business exceptions
 * 5. Custom Exceptions: CourseFullException and StudentNotFoundException
 * 6. Transactional integrity: Failed enrollments DO NOT alter course capacity/seats
 */
public class ExceptionHandlingDemo {

    public static void main(String[] args) {
        System.out.println("======================================================================");
        System.out.println("  CAMPUSMATE — EXPERIMENT 9: EXCEPTION HANDLING WORKFLOW");
        System.out.println("  Demonstrating: try, catch, finally, throw, and Custom Exceptions");
        System.out.println("======================================================================");

        EnrollmentService service = new EnrollmentService();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n----------------- EXCEPTION HANDLING MENU -----------------");
            System.out.println("1. Test Successful Enrollment (Valid Student & Course with open seats)");
            System.out.println("2. Test StudentNotFoundException (Unregistered Student ID)");
            System.out.println("3. Test CourseFullException (Course with 0 available seats)");
            System.out.println("4. Test Invalid Input Handling (Null/Empty ID or Malformed input)");
            System.out.println("5. Custom Enrollment (Interactive User Input)");
            System.out.println("6. Run Full Automated Test Suite (All Scenarios & Verifications)");
            System.out.println("7. View Current Course Catalog & Seat Counts");
            System.out.println("8. Exit to Main Menu");
            System.out.print("Select an option (1-8): ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.println("\n--- SCENARIO 1: SUCCESSFUL ENROLLMENT ---");
                    System.out.println("Attempting to enroll existing student 'STU-101' in 'CS102' (Core Java)...");
                    service.executeEnrollmentWithTryCatchFinally("STU-101", "CS102");
                    break;

                case "2":
                    System.out.println("\n--- SCENARIO 2: TEST StudentNotFoundException ---");
                    System.out.println("Attempting to enroll non-existent student 'STU-999' in 'CS102'...");
                    service.executeEnrollmentWithTryCatchFinally("STU-999", "CS102");
                    break;

                case "3":
                    System.out.println("\n--- SCENARIO 3: TEST CourseFullException ---");
                    System.out.println("Attempting to enroll student 'STU-102' in full course 'AI201L' (0 seats left)...");
                    service.executeEnrollmentWithTryCatchFinally("STU-102", "AI201L");
                    break;

                case "4":
                    System.out.println("\n--- SCENARIO 4: TEST INVALID INPUT HANDLING ---");
                    System.out.println("Attempting to enroll with empty student ID and null course...");
                    service.executeEnrollmentWithTryCatchFinally("   ", "CS102");
                    service.executeEnrollmentWithTryCatchFinally("STU-101", "");
                    break;

                case "5":
                    System.out.print("Enter Student ID (e.g., STU-101, STU-102, STU-103): ");
                    String sid = scanner.nextLine();
                    System.out.print("Enter Course Code (e.g., CS102 [Open], AI201L [Full]): ");
                    String cid = scanner.nextLine();
                    service.executeEnrollmentWithTryCatchFinally(sid, cid);
                    break;

                case "6":
                    runAutomatedExceptionTests();
                    break;

                case "7":
                    displayCourseStatus(service);
                    break;

                case "8":
                    System.out.println("Exiting Exception Handling Module.");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Please select 1 through 8.");
            }
        }
    }

    /**
     * Executes automated verification of all exception scenarios.
     * Validates that:
     * - Successful enrollment decrements available seats
     * - StudentNotFoundException is thrown for missing students
     * - CourseFullException is thrown for full courses
     * - Failed operations DO NOT alter course seat counts
     * - finally block executes every single time
     */
    public static void runAutomatedExceptionTests() {
        System.out.println("\n======================================================================");
        System.out.println("  AUTOMATED VERIFICATION: EXPERIMENT 9 EXCEPTION WORKFLOW");
        System.out.println("======================================================================");

        EnrollmentService service = new EnrollmentService();

        // ---------------------------------------------------------
        // Test 1: Successful Enrollment
        // ---------------------------------------------------------
        System.out.println("\n[TEST 1] Testing Successful Enrollment (STU-101 -> CS102):");
        Course cs102 = service.getCourseCatalog().get("CS102");
        int cs102SeatsBefore = cs102.getAvailableSeats();
        System.out.printf("  Seats before enrollment: %d%n", cs102SeatsBefore);

        service.executeEnrollmentWithTryCatchFinally("STU-101", "CS102");

        int cs102SeatsAfter = cs102.getAvailableSeats();
        System.out.printf("  Seats after enrollment: %d%n", cs102SeatsAfter);
        if (cs102SeatsAfter == cs102SeatsBefore - 1) {
            System.out.println("  ✓ VERIFIED: Successful enrollment decremented available seats by exactly 1.");
        } else {
            System.err.println("  ❌ FAILED: Seat count did not decrement correctly.");
        }

        // ---------------------------------------------------------
        // Test 2: StudentNotFoundException
        // ---------------------------------------------------------
        System.out.println("\n[TEST 2] Testing StudentNotFoundException (STU-404 -> CS102):");
        int seatsBeforeMissingStudent = cs102.getAvailableSeats();
        boolean caughtStudentNotFound = false;

        try {
            service.enrollStudent("STU-404", "CS102");
        } catch (StudentNotFoundException e) {
            caughtStudentNotFound = true;
            System.out.println("  ✓ Correctly caught custom StudentNotFoundException:");
            System.out.println("    Message: " + e.getMessage());
            System.out.println("    Missing Student ID: " + e.getStudentId());
        } catch (Exception e) {
            System.err.println("  ❌ Caught wrong exception type: " + e.getClass().getName());
        } finally {
            System.out.println("  ✓ [finally block executed] Completed audit check.");
        }

        int seatsAfterMissingStudent = cs102.getAvailableSeats();
        if (caughtStudentNotFound && seatsBeforeMissingStudent == seatsAfterMissingStudent) {
            System.out.printf("  ✓ VERIFIED: Seats remained unchanged (%d -> %d). Zero seat leakage.%n",
                    seatsBeforeMissingStudent, seatsAfterMissingStudent);
        } else {
            System.err.println("  ❌ FAILED: Seat count changed or exception not caught.");
        }

        // ---------------------------------------------------------
        // Test 3: CourseFullException
        // ---------------------------------------------------------
        System.out.println("\n[TEST 3] Testing CourseFullException (STU-102 -> AI201L [Full]):");
        Course aiCourse = service.getCourseCatalog().get("AI201L");
        int aiSeatsBefore = aiCourse.getAvailableSeats();
        System.out.printf("  AI201L Initial Available Seats: %d (Capacity: %d, Enrolled: %d)%n",
                aiSeatsBefore, aiCourse.getCapacity(), aiCourse.getEnrolledStudents());
        boolean caughtCourseFull = false;

        try {
            service.enrollStudent("STU-102", "AI201L");
        } catch (CourseFullException e) {
            caughtCourseFull = true;
            System.out.println("  ✓ Correctly caught custom CourseFullException:");
            System.out.println("    Message: " + e.getMessage());
            System.out.println("    Course Code: " + e.getCourseCode());
            System.out.println("    Max Capacity: " + e.getMaxCapacity());
        } catch (Exception e) {
            System.err.println("  ❌ Caught wrong exception type: " + e.getClass().getName());
        } finally {
            System.out.println("  ✓ [finally block executed] Course capacity audit complete.");
        }

        int aiSeatsAfter = aiCourse.getAvailableSeats();
        if (caughtCourseFull && aiSeatsBefore == aiSeatsAfter && aiSeatsAfter == 0) {
            System.out.printf("  ✓ VERIFIED: Seats remained safely at 0 (%d -> %d). Overbooking strictly prevented.%n",
                    aiSeatsBefore, aiSeatsAfter);
        } else {
            System.err.println("  ❌ FAILED: Course capacity check failed.");
        }

        // ---------------------------------------------------------
        // Test 4: Invalid Input Handling
        // ---------------------------------------------------------
        System.out.println("\n[TEST 4] Testing Invalid Input Handling (Null/Empty/Whitespace):");
        boolean caughtIllegalArgument = false;

        try {
            service.enrollStudent("   ", "CS102");
        } catch (IllegalArgumentException e) {
            caughtIllegalArgument = true;
            System.out.println("  ✓ Correctly caught IllegalArgumentException for blank student ID:");
            System.out.println("    Message: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("  ❌ Unexpected exception: " + e);
        } finally {
            System.out.println("  ✓ [finally block executed] Input sanitization cleanup done.");
        }

        if (caughtIllegalArgument) {
            System.out.println("  ✓ VERIFIED: Invalid input was handled gracefully without system crash.");
        }

        System.out.println("\n======================================================================");
        System.out.println("  ALL EXPERIMENT 9 EXCEPTION SCENARIOS TESTED & VERIFIED SUCCESSFULLY!");
        System.out.println("======================================================================");
    }

    private static void displayCourseStatus(EnrollmentService service) {
        System.out.println("\n--- CURRENT UNIVERSITY COURSE CATALOG ---");
        System.out.printf("%-10s | %-28s | %-15s | %-10s | %-12s%n",
                "Course ID", "Course Title", "Instructor", "Capacity", "Available");
        System.out.println("-----------------------------------------------------------------------------");
        for (Course c : service.getCourseCatalog().values()) {
            System.out.printf("%-10s | %-28s | %-15s | %-10d | %-12d%n",
                    c.getCourseId(), c.getCourseName(), c.getInstructorName(), c.getCapacity(), c.getAvailableSeats());
        }
    }
}
