package edu.university.exceptions;

/**
 * Exception thrown when duplicate student is found
 */
public class DuplicateStudentException extends StudentManagementException {
    private int rollNumber;
    
    public DuplicateStudentException(String message, int rollNumber) {
        super(message, "DUPLICATE_STUDENT");
        this.rollNumber = rollNumber;
    }
    
    public int getRollNumber() {
        return rollNumber;
    }
}
