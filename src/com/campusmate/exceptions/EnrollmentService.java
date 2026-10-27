package com.campusmate.exceptions;

import com.campusmate.courses.Course;
import com.campusmate.students.Student;

import java.util.HashMap;
import java.util.Map;

/**
 * Experiment 9: Exception Handling Workflow
 * 
 * Demonstrates:
 * - 'throw' for signaling custom domain business errors
 * - 'throws' in method signatures for checked exceptions
 * - Try-catch-finally control flow
 * - Transactional safety: Unsuccessful enrollments DO NOT alter available seats
 */
public class EnrollmentService {

    private final Map<String, Student> registeredStudents = new HashMap<>();
    private final Map<String, Course> courseCatalog = new HashMap<>();

    public EnrollmentService() {
        initSampleData();
    }

    private void initSampleData() {
        // Register sample students
        registerStudent(new Student("STU-101", "Aarav Patel", "aarav.p@campus.edu", "Core Java"));
        registerStudent(new Student("STU-102", "Sneha Reddy", "sneha.r@campus.edu", "Data Structures"));
        registerStudent(new Student("STU-103", "Rohan Deshmukh", "rohan.d@campus.edu", "Artificial Intelligence"));

        // Register sample courses
        // 1. Regular course with open seats
        Course javaCourse = new Course("CS102", "Core Java Programming", "Dr. M. Roy", 30);
        javaCourse.setEnrolledStudents(15); // 15 available seats
        courseCatalog.put(javaCourse.getCourseId(), javaCourse);

        // 2. High-demand course with limited capacity (Testing CourseFullException)
        Course aiLab = new Course("AI201L", "Advanced AI Lab Workshop", "Dr. P. Sen", 2);
        aiLab.setEnrolledStudents(2); // 0 available seats -> FULL!
        courseCatalog.put(aiLab.getCourseId(), aiLab);
    }

    public void registerStudent(Student student) {
        if (student != null) {
            registeredStudents.put(student.getId(), student);
        }
    }

    public void registerCourse(Course course) {
        if (course != null) {
            courseCatalog.put(course.getCourseId(), course);
        }
    }

    /**
     * Enrolls a student in a course with strict validations and custom exceptions.
     * 
     * @param studentId Unique ID of the applicant student
     * @param courseId  Target course code
     * @return Confirmation message upon successful enrollment
     * @throws StudentNotFoundException if studentId does not exist in registry
     * @throws CourseFullException      if course capacity is exhausted (availableSeats == 0)
     * @throws IllegalArgumentException if input parameters are null, empty, or malformed
     */
    public synchronized String enrollStudent(String studentId, String courseId)
            throws StudentNotFoundException, CourseFullException, IllegalArgumentException {

        // 1. Validate Invalid Inputs
        if (studentId == null || studentId.trim().isEmpty()) {
            throw new IllegalArgumentException("Validation Error: Student ID cannot be null or empty.");
        }
        if (courseId == null || courseId.trim().isEmpty()) {
            throw new IllegalArgumentException("Validation Error: Course ID cannot be null or empty.");
        }

        String trimmedStudentId = studentId.trim();
        String trimmedCourseId = courseId.trim();

        // 2. Check Student Existence
        Student student = registeredStudents.get(trimmedStudentId);
        if (student == null) {
            throw new StudentNotFoundException(trimmedStudentId, "Cannot enroll non-registered applicant.");
        }

        // 3. Check Course Existence
        Course course = courseCatalog.get(trimmedCourseId);
        if (course == null) {
            throw new IllegalArgumentException(String.format("Validation Error: Course code '%s' does not exist in university catalog.", trimmedCourseId));
        }

        // Snapshot seats prior to operation
        int seatsBefore = course.getAvailableSeats();

        // 4. Check Course Capacity
        if (course.getAvailableSeats() <= 0) {
            // Throw CourseFullException without changing any state
            throw new CourseFullException(course.getCourseId(), course.getCourseName(), course.getCapacity());
        }

        // 5. Successful Enrollment State Transition
        course.setEnrolledStudents(course.getEnrolledStudents() + 1);
        student.enrollCourse(course.getCourseName());

        int seatsAfter = course.getAvailableSeats();
        return String.format("SUCCESS: Student '%s' (%s) enrolled in '%s' (%s). Seats before: %d, Seats now: %d",
                student.getName(), student.getId(), course.getCourseName(), course.getCourseId(), seatsBefore, seatsAfter);
    }

    /**
     * Executes enrollment wrapped in a complete try-catch-finally block.
     * Demonstrates graceful recovery and guaranteed finally block execution.
     */
    public void executeEnrollmentWithTryCatchFinally(String studentId, String courseId) {
        System.out.printf("%n>>> Attempting enrollment: Student [%s] -> Course [%s]%n", studentId, courseId);
        boolean operationSucceeded = false;

        try {
            System.out.println("  1. [TRY BLOCK ENTERED] Initiating verification pipeline...");
            String result = enrollStudent(studentId, courseId);
            System.out.println("  2. [TRY SUCCESS] " + result);
            operationSucceeded = true;

        } catch (StudentNotFoundException e) {
            System.out.println("  2. [CATCH BLOCK - StudentNotFoundException]");
            System.out.println("     ⚠️ " + e.getMessage());
            System.out.println("     Recovery: Prompting student to complete admission registration first.");

        } catch (CourseFullException e) {
            System.out.println("  2. [CATCH BLOCK - CourseFullException]");
            System.out.println("     ⚠️ " + e.getMessage());
            System.out.println("     Recovery: Student placed on waitlist or offered elective alternative.");

        } catch (IllegalArgumentException e) {
            System.out.println("  2. [CATCH BLOCK - IllegalArgumentException]");
            System.out.println("     ⚠️ " + e.getMessage());
            System.out.println("     Recovery: Input format error; aborting transaction cleanly.");

        } catch (Exception e) {
            System.out.println("  2. [CATCH BLOCK - General Exception]");
            System.out.println("     ⚠️ Unexpected error: " + e.getMessage());

        } finally {
            // FINALLY: ALWAYS executes regardless of success or exception
            Course course = courseCatalog.get(courseId != null ? courseId.trim() : "");
            int availableSeats = (course != null) ? course.getAvailableSeats() : -1;

            System.out.println("  3. [FINALLY BLOCK EXECUTED]");
            System.out.printf("     [Audit & Cleanup] Operation status: %s | Course '%s' Available Seats: %s%n",
                    operationSucceeded ? "COMMITTED" : "ROLLED BACK / UNCHANGED",
                    courseId,
                    availableSeats >= 0 ? availableSeats : "N/A");
            System.out.println("     Notice: Unsuccessful enrollments guaranteed zero seat leakage.");
        }
    }

    public Map<String, Student> getRegisteredStudents() {
        return registeredStudents;
    }

    public Map<String, Course> getCourseCatalog() {
        return courseCatalog;
    }
}
