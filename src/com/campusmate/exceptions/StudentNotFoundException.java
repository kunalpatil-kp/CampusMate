package com.campusmate.exceptions;

/**
 * Custom Checked Exception: StudentNotFoundException
 * 
 * Thrown when an operation references a student ID that does not exist
 * in the campus registration records.
 */
public class StudentNotFoundException extends Exception {

    private final String searchedStudentId;

    public StudentNotFoundException(String message) {
        super(message);
        this.searchedStudentId = "UNKNOWN";
    }

    public StudentNotFoundException(String searchedStudentId, String details) {
        super(String.format("Record Lookup Failed: Student ID '%s' was not found in campus records. Details: %s",
                searchedStudentId, details));
        this.searchedStudentId = searchedStudentId;
    }

    public String getSearchedStudentId() {
        return searchedStudentId;
    }

    public String getStudentId() {
        return searchedStudentId;
    }
}
