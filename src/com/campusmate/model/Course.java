package com.campusmate.model;

/**
 * Backward-compatibility wrapper extending com.campusmate.courses.Course.
 */
public class Course extends com.campusmate.courses.Course {

    public Course() {
        super();
    }

    public Course(String courseName, String instructorName, int capacity) {
        super(courseName, instructorName, capacity);
    }

    public Course(String courseId, String courseName, String instructorName, int capacity) {
        super(courseId, courseName, instructorName, capacity);
    }
}
