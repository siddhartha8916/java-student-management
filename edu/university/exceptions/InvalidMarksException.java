package edu.university.exceptions;

/**
 * Exception thrown when invalid marks are provided
 */
public class InvalidMarksException extends StudentManagementException {
    private int invalidMark;
    private int subjectIndex;
    
    public InvalidMarksException(String message, int invalidMark, int subjectIndex) {
        super(message, "INVALID_MARKS");
        this.invalidMark = invalidMark;
        this.subjectIndex = subjectIndex;
    }
    
    public int getInvalidMark() {
        return invalidMark;
    }
    
    public int getSubjectIndex() {
        return subjectIndex;
    }
}
