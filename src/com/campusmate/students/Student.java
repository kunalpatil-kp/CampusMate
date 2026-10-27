package com.campusmate.students;

import com.campusmate.model.Person;
import java.util.Objects;

/**
 * Experiment 7: User-Defined Packages (Package: com.campusmate.students)
 * 
 * Demonstrates:
 * - Declaring a user-defined package: 'package com.campusmate.students;'
 * - Importing classes across packages: 'import com.campusmate.model.Person;'
 * - Encapsulation, inheritance, and clean domain organization.
 */
public class Student extends Person {
    private String email;
    private String courseName;
    private double marks;

    public Student() {
        super("STU-000", "Unknown Student");
        this.email = "not.provided@campus.edu";
        this.courseName = "Unassigned";
        this.marks = 0.0;
    }

    public Student(String studentId, String name, String email, String courseName) {
        this(studentId, name, email, courseName, 0.0);
    }

    public Student(String studentId, String name, String email, String courseName, double marks) {
        super(studentId, name);
        this.email = email;
        this.courseName = courseName;
        this.marks = marks;
    }

    public void enrollCourse(String newCourse) {
        this.courseName = newCourse;
        System.out.printf("🎓 Student %s (%s) enrolled in: %s%n", name, id, newCourse);
    }

    @Override
    public void displayDetails() {
        System.out.println("----------------------------------------");
        System.out.println("Role        : Student 👨‍🎓 (Package: com.campusmate.students)");
        System.out.println("Student ID  : " + id);
        System.out.println("Full Name   : " + name);
        System.out.println("Email       : " + email);
        System.out.println("Enrolled In : " + courseName);
        System.out.println("----------------------------------------");
    }

    public void displayStudentInfo() {
        displayDetails();
    }

    public String getStudentId() {
        return getId();
    }

    public void setStudentId(String studentId) {
        setId(studentId);
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    // hashCode and equals based on student ID for Collection uniqueness
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(id, student.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("Student[ID=%s, Name=%s, Course=%s, Marks=%.1f]", id, name, courseName, marks);
    }
}
