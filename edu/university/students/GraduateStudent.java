package edu.university.students;

import edu.university.exceptions.*;

/**
 * Graduate Student class extending EnhancedStudent
 * Demonstrates inheritance and method overriding
 */
public class GraduateStudent extends EnhancedStudent {
    private String thesisTitle;
    private String supervisor;
    private double gpa;
    
    public GraduateStudent(String name, int rollNumber, String email, String phoneNumber,
                          String department, int semester, int[] marks, 
                          String thesisTitle, String supervisor) throws InvalidMarksException {
        super(name, rollNumber, email, phoneNumber, department, semester, marks);
        this.thesisTitle = thesisTitle;
        this.supervisor = supervisor;
        calculateGPA();
    }
    
    // Calculate GPA (4.0 scale)
    private void calculateGPA() {
        if (percentage >= 90) gpa = 4.0;
        else if (percentage >= 80) gpa = 3.0 + (percentage - 80) / 10.0;
        else if (percentage >= 70) gpa = 2.0 + (percentage - 70) / 10.0;
        else if (percentage >= 60) gpa = 1.0 + (percentage - 60) / 10.0;
        else gpa = 0.0;
    }
    
    // Getters
    public String getThesisTitle() {
        return thesisTitle;
    }
    
    public String getSupervisor() {
        return supervisor;
    }
    
    public double getGpa() {
        return gpa;
    }
    
    // Setters
    public void setThesisTitle(String thesisTitle) {
        this.thesisTitle = thesisTitle;
    }
    
    public void setSupervisor(String supervisor) {
        this.supervisor = supervisor;
    }
    
    // Override methods to include graduate-specific information
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Student Type: Graduate");
        System.out.println("Thesis Title: " + thesisTitle);
        System.out.println("Supervisor: " + supervisor);
        System.out.printf("GPA: %.2f\n", gpa);
    }
    
    @Override
    public String getRole() {
        return "Graduate Student";
    }
    
    @Override
    public boolean isEligibleForPromotion() {
        return percentage >= 60; // Higher requirement for graduate students
    }
    
    @Override
    public String getPerformanceLevel() {
        String baseLevel = super.getPerformanceLevel();
        return baseLevel + " (Graduate Level)";
    }
    
    // Override calculate grade to recalculate GPA
    @Override
    protected void calculateGrade() {
        super.calculateGrade();
        calculateGPA();
    }
    
    // Graduate-specific method
    public boolean isEligibleForPhD() {
        return gpa >= 3.5 && percentage >= 85;
    }
}
