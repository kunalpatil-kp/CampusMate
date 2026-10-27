package com.campusmate.model;

/**
 * Experiment 1: Classes and Objects
 * 
 * The Book class represents a library book item in CampusMate.
 * Demonstrates:
 * - Creating custom classes
 * - Instantiating multiple book objects
 * - Accessing and modifying attributes via getters and setters
 */
public class Book {
    // Member attributes
    private String bookId;
    private String title;
    private String author;

    /**
     * Default Constructor
     */
    public Book() {
        this.bookId = "BK-000";
        this.title = "Untitled Book";
        this.author = "Unknown Author";
    }

    /**
     * Parameterized Constructor
     * 
     * @param bookId  Unique identifier for the book
     * @param title   Title of the book
     * @param author  Author of the book
     */
    public Book(String bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
    }

    // --- Getter and Setter Methods ---

    public String getBookId() {
        return bookId;
    }

    public void setBookId(String bookId) {
        this.bookId = bookId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    /**
     * Displays book details to the console.
     */
    public void displayBookInfo() {
        System.out.println("----------------------------------------");
        System.out.println("Book ID : " + bookId);
        System.out.println("Title   : " + title);
        System.out.println("Author  : " + author);
        System.out.println("----------------------------------------");
    }

    @Override
    public String toString() {
        return "Book[ID=" + bookId + ", Title=" + title + ", Author=" + author + "]";
    }
}
