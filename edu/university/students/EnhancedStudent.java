package edu.university.students;

import edu.university.exceptions.*;

/**
 * Enhanced Student class extending Person
 * Demonstrates inheritance, encapsulation, and exception handling
 */
public class EnhancedStudent extends Person {
    protected int[] marks;
    protected double percentage;
    protected char grade;
    protected String department;
    protected int semester;
    
    // Static variable for tracking total students
    private static int totalStudents = 0;
    
    // Constructor
    public EnhancedStudent(String name, int rollNumber, String email, String phoneNumber, 
                          String department, int semester, int[] marks) throws InvalidMarksException {
        super(name, rollNumber, email, phoneNumber);
        this.department = department;
        this.semester = semester;
        validateAndSetMarks(marks);
        calculateGrade();
        totalStudents++;
    }
    
    // Validate marks and throw exception if invalid
    private void validateAndSetMarks(int[] marks) throws InvalidMarksException {
        if (marks == null || marks.length != 5) {
            throw new InvalidMarksException("Marks array must contain exactly 5 subjects", 0, -1);
        }
        
        for (int i = 0; i < marks.length; i++) {
            if (marks[i] < 0 || marks[i] > 100) {
                throw new InvalidMarksException(
                    "Invalid marks for subject " + (i + 1) + ": " + marks[i] + 
                    ". Marks must be between 0 and 100.", marks[i], i);
            }
        }
        this.marks = marks.clone();
    }
    
    // Calculate percentage and grade
    protected void calculateGrade() {
        int total = 0;
        for (int mark : marks) {
            total += mark;
        }
        percentage = total / (double) marks.length;
        
        if (percentage >= 90) {
            grade = 'A';
        } else if (percentage >= 80) {
            grade = 'B';
        } else if (percentage >= 70) {
            grade = 'C';
        } else if (percentage >= 60) {
            grade = 'D';
        } else {
            grade = 'F';
        }
    }
    
    // Getters
    public int getRollNumber() {
        return getId();
    }
    
    public int[] getMarks() {
        return marks.clone();
    }
    
    public double getPercentage() {
        return percentage;
    }
    
    public char getGrade() {
        return grade;
    }
    
    public String getDepartment() {
        return department;
    }
    
    public int getSemester() {
        return semester;
    }
    
    public static int getTotalStudents() {
        return totalStudents;
    }
    
    // Setters with validation
    public void updateMarks(int[] newMarks) throws InvalidMarksException {
        validateAndSetMarks(newMarks);
        calculateGrade();
    }
    
    public void setSemester(int semester) {
        this.semester = semester;
    }
    
    // Override abstract methods from Person
    @Override
    public void displayInfo() {
        System.out.println("=== Student Information ===");
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + id);
        System.out.println("Department: " + department);
        System.out.println("Semester: " + semester);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phoneNumber);
        System.out.print("Marks: ");
        for (int mark : marks) {
            System.out.print(mark + " ");
        }
        System.out.printf("\nPercentage: %.2f%%\n", percentage);
        System.out.println("Grade: " + grade);
    }
    
    @Override
    public String getRole() {
        return "Student";
    }
    
    // Override polymorphic method
    @Override
    public String getContactInfo() {
        return super.getContactInfo() + ", Department: " + department;
    }
    
    // Method to check if student is eligible for next semester
    public boolean isEligibleForPromotion() {
        return percentage >= 40; // 40% is passing grade
    }
    
    // Method to get performance level
    public String getPerformanceLevel() {
        if (percentage >= 90) return "Excellent";
        else if (percentage >= 80) return "Very Good";
        else if (percentage >= 70) return "Good";
        else if (percentage >= 60) return "Average";
        else if (percentage >= 40) return "Below Average";
        else return "Poor";
    }
    
    @Override
    public String toString() {
        return String.format("%s - %s (%s) - Grade: %c", 
                super.toString(), department, getPerformanceLevel(), grade);
    }
}
