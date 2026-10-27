package com.campusmate.model;

/**
 * Backward-compatibility wrapper extending com.campusmate.students.Student.
 * Preserves legacy package references while delegating to the primary package.
 */
public class Student extends com.campusmate.students.Student {

    public Student() {
        super();
    }

    public Student(String studentId, String name, String email, String courseName) {
        super(studentId, name, email, courseName);
    }

    public Student(String studentId, String name, String email, String courseName, double marks) {
        super(studentId, name, email, courseName, marks);
    }
}
