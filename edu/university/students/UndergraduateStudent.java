package edu.university.students;

import edu.university.exceptions.*;

/**
 * Undergraduate Student class extending EnhancedStudent
 * Demonstrates inheritance and polymorphism
 */
public class UndergraduateStudent extends EnhancedStudent {
    private String major;
    private String minor;
    private boolean isScholarshipEligible;
    
    public UndergraduateStudent(String name, int rollNumber, String email, String phoneNumber,
                               String department, int semester, int[] marks,
                               String major, String minor) throws InvalidMarksException {
        super(name, rollNumber, email, phoneNumber, department, semester, marks);
        this.major = major;
        this.minor = minor;
        checkScholarshipEligibility();
    }
    
    // Check scholarship eligibility
    private void checkScholarshipEligibility() {
        isScholarshipEligible = percentage >= 85; // 85% for scholarship
    }
    
    // Getters
    public String getMajor() {
        return major;
    }
    
    public String getMinor() {
        return minor;
    }
    
    public boolean isScholarshipEligible() {
        return isScholarshipEligible;
    }
    
    // Setters
    public void setMajor(String major) {
        this.major = major;
    }
    
    public void setMinor(String minor) {
        this.minor = minor;
    }
    
    // Override methods
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Student Type: Undergraduate");
        System.out.println("Major: " + major);
        System.out.println("Minor: " + (minor != null ? minor : "None"));
        System.out.println("Scholarship Eligible: " + (isScholarshipEligible ? "Yes" : "No"));
    }
    
    @Override
    public String getRole() {
        return "Undergraduate Student";
    }
    
    @Override
    public String getPerformanceLevel() {
        String baseLevel = super.getPerformanceLevel();
        if (isScholarshipEligible) {
            baseLevel += " (Scholarship Eligible)";
        }
        return baseLevel + " (Undergraduate Level)";
    }
    
    // Override calculate grade to check scholarship eligibility
    @Override
    protected void calculateGrade() {
        super.calculateGrade();
        checkScholarshipEligibility();
    }
    
    // Undergraduate-specific methods
    public boolean canGraduate() {
        return semester >= 8 && percentage >= 50; // 8 semesters and 50% to graduate
    }
    
    public String getAcademicStanding() {
        if (percentage >= 90) return "Summa Cum Laude";
        else if (percentage >= 85) return "Magna Cum Laude";
        else if (percentage >= 80) return "Cum Laude";
        else if (percentage >= 70) return "Good Standing";
        else if (percentage >= 60) return "Satisfactory";
        else return "Academic Probation";
    }
}
