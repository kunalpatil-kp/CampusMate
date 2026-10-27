package com.campusmate.model;

/**
 * Experiment 4: Inheritance and Polymorphism (Subclass 3)
 * 
 * AdminStaff extends Person, representing administrative campus personnel.
 * Demonstrates:
 * - Specialization of base class Person
 * - Implementing manageRecords() behavior
 * - Overriding displayDetails() for dynamic method dispatch
 */
public class AdminStaff extends Person {
    private String officeSection;
    private String roleTitle;

    /**
     * Default Constructor
     */
    public AdminStaff() {
        super("ADM-000", "Admin Officer");
        this.officeSection = "Academic Section";
        this.roleTitle = "Registrar Executive";
    }

    /**
     * Parameterized Constructor
     * 
     * @param staffId        Unique administrative staff code
     * @param name           Full name
     * @param officeSection  Administrative department / desk
     * @param roleTitle      Title (e.g. Admission In-Charge, Exam Controller)
     */
    public AdminStaff(String staffId, String name, String officeSection, String roleTitle) {
        super(staffId, name);
        this.officeSection = officeSection;
        this.roleTitle = roleTitle;
    }

    // --- Admin-specific Behaviors ---

    /**
     * Manages university files, certificates, or admission records.
     * 
     * @param action   Action taken (e.g. "Verified admission for", "Archived transcript for")
     * @param recordId Associated record identification string
     */
    public void manageRecords(String action, String recordId) {
        System.out.printf("📁 AdminStaff %s (%s) %s: Record [%s]%n",
                name, roleTitle, action, recordId);
    }

    // --- Overridden Method (Runtime Polymorphism) ---

    @Override
    public void displayDetails() {
        System.out.println("----------------------------------------");
        System.out.println("Role        : Administrative Staff 🏢");
        System.out.println("Staff ID    : " + id);
        System.out.println("Name        : " + name);
        System.out.println("Office Sec  : " + officeSection);
        System.out.println("Title/Role  : " + roleTitle);
        System.out.println("----------------------------------------");
    }

    // --- Getters & Setters ---

    public String getOfficeSection() {
        return officeSection;
    }

    public void setOfficeSection(String officeSection) {
        this.officeSection = officeSection;
    }

    public String getRoleTitle() {
        return roleTitle;
    }

    public void setRoleTitle(String roleTitle) {
        this.roleTitle = roleTitle;
    }

    @Override
    public String toString() {
        return "AdminStaff[ID=" + id + ", Name=" + name + ", Office=" + officeSection + ", Role=" + roleTitle + "]";
    }
}
