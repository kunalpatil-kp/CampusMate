package com.campusmate.exceptions;

/**
 * Custom Checked Exception: CourseFullException
 * 
 * Thrown when a student attempts to enroll in a course whose capacity
 * has already been reached (availableSeats == 0).
 */
public class CourseFullException extends Exception {

    private final String courseId;
    private final int capacity;

    public CourseFullException(String message) {
        super(message);
        this.courseId = "UNKNOWN";
        this.capacity = 0;
    }

    public CourseFullException(String courseId, String courseName, int capacity) {
        super(String.format("Enrollment Rejected: Course '%s' (%s) is FULL (Capacity: %d/%d seats filled).",
                courseName, courseId, capacity, capacity));
        this.courseId = courseId;
        this.capacity = capacity;
    }

    public String getCourseId() {
        return courseId;
    }

    public String getCourseCode() {
        return courseId;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getMaxCapacity() {
        return capacity;
    }
}
