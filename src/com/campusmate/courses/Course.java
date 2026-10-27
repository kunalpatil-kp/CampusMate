package com.campusmate.courses;

import java.util.Objects;

/**
 * Experiment 7: User-Defined Packages (Package: com.campusmate.courses)
 * 
 * Demonstrates:
 * - Organizing academic courses in dedicated package 'com.campusmate.courses'
 * - Static counter for unique ID generation
 * - Default and parameterized constructors
 */
public class Course {
    private static int idCounter = 101;

    private String courseId;
    private String courseName;
    private String instructorName;
    private int capacity;
    private int enrolledStudents;

    public Course() {
        this.courseId = "CRS-" + idCounter++;
        this.courseName = "General Elective";
        this.instructorName = "Staff Faculty";
        this.capacity = 30;
        this.enrolledStudents = 0;
    }

    public Course(String courseName, String instructorName, int capacity) {
        this.courseId = "CRS-" + idCounter++;
        this.courseName = courseName;
        this.instructorName = instructorName;
        this.capacity = capacity;
        this.enrolledStudents = 0;
    }

    public Course(String courseId, String courseName, String instructorName, int capacity) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.instructorName = instructorName;
        this.capacity = capacity;
        this.enrolledStudents = 0;
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getInstructorName() {
        return instructorName;
    }

    public void setInstructorName(String instructorName) {
        this.instructorName = instructorName;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getEnrolledStudents() {
        return enrolledStudents;
    }

    public void setEnrolledStudents(int enrolledStudents) {
        this.enrolledStudents = enrolledStudents;
    }

    public int getAvailableSeats() {
        return Math.max(0, capacity - enrolledStudents);
    }

    public void displayCourseInfo() {
        System.out.println("----------------------------------------");
        System.out.println("Package     : com.campusmate.courses");
        System.out.println("Course ID   : " + courseId);
        System.out.println("Course Name : " + courseName);
        System.out.println("Instructor  : " + instructorName);
        System.out.println("Capacity    : " + capacity + " students");
        System.out.println("Enrolled    : " + enrolledStudents + " students");
        System.out.println("Available   : " + getAvailableSeats() + " seats");
        System.out.println("----------------------------------------");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return Objects.equals(courseId, course.courseId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(courseId);
    }

    @Override
    public String toString() {
        return "Course[ID=" + courseId + ", Name=" + courseName + ", Instructor=" + instructorName + ", Capacity=" + capacity + "]";
    }
}
