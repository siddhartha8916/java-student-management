package edu.university.exceptions;

/**
 * Exception thrown when database operations fail
 */
public class DatabaseFullException extends StudentManagementException {
    private int currentSize;
    private int maxSize;
    
    public DatabaseFullException(String message, int currentSize, int maxSize) {
        super(message, "DATABASE_FULL");
        this.currentSize = currentSize;
        this.maxSize = maxSize;
    }
    
    public int getCurrentSize() {
        return currentSize;
    }
    
    public int getMaxSize() {
        return maxSize;
    }
}
