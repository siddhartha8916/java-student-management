package edu.university.exceptions;

/**
 * Base exception class for Student Management System
 * Demonstrates custom exception hierarchy
 */
public class StudentManagementException extends Exception {
    private String errorCode;
    
    public StudentManagementException(String message) {
        super(message);
    }
    
    public StudentManagementException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode;
    }
    
    public StudentManagementException(String message, Throwable cause) {
        super(message, cause);
    }
    
    public String getErrorCode() {
        return errorCode;
    }
    
    @Override
    public String toString() {
        return "StudentManagementException{" +
                "errorCode='" + errorCode + '\'' +
                ", message='" + getMessage() + '\'' +
                '}';
    }
}
