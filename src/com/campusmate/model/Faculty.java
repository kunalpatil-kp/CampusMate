package com.campusmate.model;

/**
 * Experiment 4: Inheritance and Polymorphism (Subclass 2)
 * 
 * Faculty extends Person, representing a professor/instructor in CampusMate.
 * Demonstrates:
 * - Specialization of base class Person
 * - Implementing gradeStudent() behavior
 * - Overriding displayDetails() for dynamic method dispatch
 */
public class Faculty extends Person {
    private String department;
    private String designation;

    /**
     * Default Constructor
     */
    public Faculty() {
        super("FAC-000", "Staff Instructor");
        this.department = "General Science";
        this.designation = "Lecturer";
    }

    /**
     * Parameterized Constructor
     * 
     * @param facultyId   Unique faculty code (e.g. FAC-201)
     * @param name        Professor's full name
     * @param department  Academic department
     * @param designation Professional title (Assistant Professor, HOD, etc.)
     */
    public Faculty(String facultyId, String name, String department, String designation) {
        super(facultyId, name);
        this.department = department;
        this.designation = designation;
    }

    // --- Faculty-specific Behaviors ---

    /**
     * Grades an enrolled student's assignment or course examination.
     * 
     * @param student The student being evaluated
     * @param grade   The awarded grade (e.g. "A+", "O", "B")
     */
    public void gradeStudent(Student student, String grade) {
        if (student == null) {
            System.out.println("Grading failed: Student reference cannot be null.");
            return;
        }
        System.out.printf("📝 Faculty %s (%s) graded %s (%s) with: [%s]%n",
                name, designation, student.getName(), student.getId(), grade);
    }

    // --- Overridden Method (Runtime Polymorphism) ---

    @Override
    public void displayDetails() {
        System.out.println("----------------------------------------");
        System.out.println("Role        : Faculty Member 👨‍🏫");
        System.out.println("Faculty ID  : " + id);
        System.out.println("Name        : " + name);
        System.out.println("Department  : " + department);
        System.out.println("Designation : " + designation);
        System.out.println("----------------------------------------");
    }

    // --- Getters & Setters ---

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    @Override
    public String toString() {
        return "Faculty[ID=" + id + ", Name=" + name + ", Dept=" + department + ", Designation=" + designation + "]";
    }
}
