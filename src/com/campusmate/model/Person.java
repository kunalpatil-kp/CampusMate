package com.campusmate.model;

/**
 * Experiment 4: Inheritance and Polymorphism (Base Class)
 * 
 * The Person class serves as the generalized superclass for all campus individuals
 * (Students, Faculty, and AdminStaff).
 * 
 * Demonstrates:
 * - Generalization and inheritance hierarchy
 * - Shared protected/private fields
 * - A base displayDetails() method designed to be overridden by subclasses
 */
public class Person {
    // Protected attributes allow direct access to derived subclasses
    protected String id;
    protected String name;

    /**
     * Default Constructor
     */
    public Person() {
        this.id = "P-000";
        this.name = "Unknown Person";
    }

    /**
     * Parameterized Constructor
     * 
     * @param id   Unique identification code
     * @param name Full legal name
     */
    public Person(String id, String name) {
        this.id = id;
        this.name = name;
    }

    // --- Getters and Setters ---

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    /**
     * Base method to display details.
     * Subclasses will override this method to demonstrate Dynamic Method Dispatch (Runtime Polymorphism).
     */
    public void displayDetails() {
        System.out.println("----------------------------------------");
        System.out.println("Role        : General Campus Person");
        System.out.println("ID          : " + id);
        System.out.println("Name        : " + name);
        System.out.println("----------------------------------------");
    }

    @Override
    public String toString() {
        return "Person[ID=" + id + ", Name=" + name + "]";
    }
}
