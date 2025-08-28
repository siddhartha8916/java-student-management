import edu.university.students.*;
import edu.university.exceptions.*;
import java.util.*;

/**
 * Enhanced Student Management System demonstrating:
 * - Packages and imports
 * - Inheritance (Person -> EnhancedStudent -> GraduateStudent/UndergraduateStudent)
 * - Polymorphism (method overriding, interface implementations)
 * - Exception handling (custom exceptions, try-catch blocks)
 * - Encapsulation (private fields, getters/setters)
 */
public class EnhancedStudentManagementSystem {
    private EnhancedStudentDatabase database;
    private Scanner scanner;
    
    public EnhancedStudentManagementSystem() {
        database = new EnhancedStudentDatabase();
        scanner = new Scanner(System.in);
    }
    
    // Display main menu
    private void displayMenu() {
        System.out.println("\n========== Enhanced Student Management System ==========");
        System.out.println("1. Add Undergraduate Student");
        System.out.println("2. Add Graduate Student");
        System.out.println("3. Search Student by Roll Number");
        System.out.println("4. Display Students by Department");
        System.out.println("5. Display Students by Grade");
        System.out.println("6. Display Scholarship Eligible Students");
        System.out.println("7. Display PhD Eligible Students");
        System.out.println("8. Update Student Marks");
        System.out.println("9. Display All Students");
        System.out.println("10. Display System Statistics");
        System.out.println("11. Remove Student");
        System.out.println("12. Exit");
        System.out.print("Enter your choice: ");
    }
    
    // Add undergraduate student with exception handling
    private void addUndergraduateStudent() {
        try {
            System.out.println("\n=== Adding Undergraduate Student ===");
            
            System.out.print("Enter Name: ");
            String name = scanner.nextLine();
            
            System.out.print("Enter Roll Number: ");
            int rollNumber = Integer.parseInt(scanner.nextLine());
            
            System.out.print("Enter Email: ");
            String email = scanner.nextLine();
            
            System.out.print("Enter Phone Number: ");
            String phone = scanner.nextLine();
            
            System.out.print("Enter Department: ");
            String department = scanner.nextLine();
            
            System.out.print("Enter Semester: ");
            int semester = Integer.parseInt(scanner.nextLine());
            
            System.out.print("Enter Major: ");
            String major = scanner.nextLine();
            
            System.out.print("Enter Minor (or press Enter for none): ");
            String minor = scanner.nextLine();
            if (minor.trim().isEmpty()) {
                minor = null;
            }
            
            int[] marks = inputMarks();
            
            UndergraduateStudent student = new UndergraduateStudent(
                name, rollNumber, email, phone, department, semester, marks, major, minor);
            
            database.addStudent(student);
            
        } catch (InvalidMarksException e) {
            System.err.println("Invalid Marks Error: " + e.getMessage());
            System.err.println("Error Code: " + e.getErrorCode());
        } catch (DuplicateStudentException e) {
            System.err.println("Duplicate Student Error: " + e.getMessage());
            System.err.println("Roll Number: " + e.getRollNumber());
        } catch (DatabaseFullException e) {
            System.err.println("Database Full Error: " + e.getMessage());
            System.err.println("Current Size: " + e.getCurrentSize() + "/" + e.getMaxSize());
        } catch (NumberFormatException e) {
            System.err.println("Invalid number format. Please enter valid numbers.");
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
        }
    }
    
    // Add graduate student with exception handling
    private void addGraduateStudent() {
        try {
            System.out.println("\n=== Adding Graduate Student ===");
            
            System.out.print("Enter Name: ");
            String name = scanner.nextLine();
            
            System.out.print("Enter Roll Number: ");
            int rollNumber = Integer.parseInt(scanner.nextLine());
            
            System.out.print("Enter Email: ");
            String email = scanner.nextLine();
            
            System.out.print("Enter Phone Number: ");
            String phone = scanner.nextLine();
            
            System.out.print("Enter Department: ");
            String department = scanner.nextLine();
            
            System.out.print("Enter Semester: ");
            int semester = Integer.parseInt(scanner.nextLine());
            
            System.out.print("Enter Thesis Title: ");
            String thesisTitle = scanner.nextLine();
            
            System.out.print("Enter Supervisor: ");
            String supervisor = scanner.nextLine();
            
            int[] marks = inputMarks();
            
            GraduateStudent student = new GraduateStudent(
                name, rollNumber, email, phone, department, semester, marks, thesisTitle, supervisor);
            
            database.addStudent(student);
            
        } catch (InvalidMarksException e) {
            System.err.println("Invalid Marks Error: " + e.getMessage());
        } catch (DuplicateStudentException e) {
            System.err.println("Duplicate Student Error: " + e.getMessage());
        } catch (DatabaseFullException e) {
            System.err.println("Database Full Error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Invalid number format. Please enter valid numbers.");
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
        }
    }
    
    // Input marks with validation
    private int[] inputMarks() throws InvalidMarksException {
        System.out.println("Enter marks for 5 subjects (0-100):");
        int[] marks = new int[5];
        
        for (int i = 0; i < 5; i++) {
            System.out.print("Subject " + (i + 1) + ": ");
            try {
                marks[i] = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                throw new InvalidMarksException("Invalid marks format for subject " + (i + 1), 0, i);
            }
        }
        return marks;
    }
    
    // Search student - demonstrates polymorphism
    private void searchStudent() {
        try {
            System.out.print("Enter roll number to search: ");
            int rollNumber = Integer.parseInt(scanner.nextLine());
            
            EnhancedStudent student = database.findStudentByRollNumber(rollNumber);
            if (student != null) {
                System.out.println("\n=== Student Found ===");
                student.displayInfo(); // Polymorphic call
                
                // Display type-specific information
                if (student instanceof UndergraduateStudent) {
                    UndergraduateStudent undergrad = (UndergraduateStudent) student;
                    System.out.println("Academic Standing: " + undergrad.getAcademicStanding());
                    System.out.println("Can Graduate: " + (undergrad.canGraduate() ? "Yes" : "No"));
                } else if (student instanceof GraduateStudent) {
                    GraduateStudent grad = (GraduateStudent) student;
                    System.out.println("PhD Eligible: " + (grad.isEligibleForPhD() ? "Yes" : "No"));
                }
            } else {
                System.out.println("Student not found!");
            }
        } catch (NumberFormatException e) {
            System.err.println("Invalid roll number format.");
        }
    }
    
    // Display students by department
    private void displayStudentsByDepartment() {
        System.out.print("Enter department name: ");
        String department = scanner.nextLine();
        
        List<EnhancedStudent> students = database.getStudentsByDepartment(department);
        if (students.isEmpty()) {
            System.out.println("No students found in department: " + department);
        } else {
            System.out.println("\n=== Students in " + department + " Department ===");
            displayStudentList(students);
        }
    }
    
    // Display students by grade
    private void displayStudentsByGrade() {
        try {
            System.out.print("Enter minimum grade (A/B/C/D): ");
            String input = scanner.nextLine().toUpperCase();
            if (input.length() != 1 || input.charAt(0) < 'A' || input.charAt(0) > 'D') {
                System.out.println("Invalid grade. Please enter A, B, C, or D.");
                return;
            }
            
            char minGrade = input.charAt(0);
            List<EnhancedStudent> students = database.getStudentsByMinGrade(minGrade);
            
            if (students.isEmpty()) {
                System.out.println("No students found with grade " + minGrade + " or above.");
            } else {
                System.out.println("\n=== Students with Grade " + minGrade + " or Above ===");
                displayStudentList(students);
            }
        } catch (Exception e) {
            System.err.println("Error processing grade filter: " + e.getMessage());
        }
    }
    
    // Display scholarship eligible students
    private void displayScholarshipEligibleStudents() {
        List<UndergraduateStudent> students = database.getScholarshipEligibleStudents();
        if (students.isEmpty()) {
            System.out.println("No scholarship eligible students found.");
        } else {
            System.out.println("\n=== Scholarship Eligible Students ===");
            for (UndergraduateStudent student : students) {
                student.displayInfo();
                System.out.println("Academic Standing: " + student.getAcademicStanding());
                System.out.println("----------------------------");
            }
        }
    }
    
    // Display PhD eligible students
    private void displayPhDEligibleStudents() {
        List<GraduateStudent> students = database.getPhDEligibleStudents();
        if (students.isEmpty()) {
            System.out.println("No PhD eligible students found.");
        } else {
            System.out.println("\n=== PhD Eligible Students ===");
            for (GraduateStudent student : students) {
                student.displayInfo();
                System.out.println("----------------------------");
            }
        }
    }
    
    // Update student marks
    private void updateStudentMarks() {
        try {
            System.out.print("Enter roll number: ");
            int rollNumber = Integer.parseInt(scanner.nextLine());
            
            int[] newMarks = inputMarks();
            database.updateStudentMarks(rollNumber, newMarks);
            
        } catch (InvalidMarksException e) {
            System.err.println("Invalid marks error: " + e.getMessage());
        } catch (StudentManagementException e) {
            System.err.println("Error updating marks: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Invalid roll number format.");
        }
    }
    
    // Display all students
    private void displayAllStudents() {
        List<EnhancedStudent> students = database.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students in the database.");
        } else {
            System.out.println("\n=== All Students ===");
            displayStudentList(students);
        }
    }
    
    // Display system statistics
    private void displayStatistics() {
        Map<String, Object> stats = database.getStatistics();
        
        System.out.println("\n=== System Statistics ===");
        System.out.println("Total Students: " + stats.get("totalStudents"));
        System.out.println("Undergraduate Students: " + stats.get("undergraduateCount"));
        System.out.println("Graduate Students: " + stats.get("graduateCount"));
        System.out.println("Scholarship Eligible: " + stats.get("scholarshipEligible"));
        System.out.println("PhD Eligible: " + stats.get("phdEligible"));
        System.out.printf("Average Percentage: %.2f%%\n", (Double) stats.get("averagePercentage"));
        
        @SuppressWarnings("unchecked")
        Map<String, Integer> deptDist = (Map<String, Integer>) stats.get("departmentDistribution");
        System.out.println("\nDepartment Distribution:");
        for (Map.Entry<String, Integer> entry : deptDist.entrySet()) {
            System.out.println("  " + entry.getKey() + ": " + entry.getValue() + " students");
        }
    }
    
    // Remove student
    private void removeStudent() {
        try {
            System.out.print("Enter roll number to remove: ");
            int rollNumber = Integer.parseInt(scanner.nextLine());
            
            if (database.removeStudent(rollNumber)) {
                System.out.println("Student removed successfully.");
            } else {
                System.out.println("Student not found.");
            }
        } catch (NumberFormatException e) {
            System.err.println("Invalid roll number format.");
        }
    }
    
    // Helper method to display student list
    private void displayStudentList(List<EnhancedStudent> students) {
        for (EnhancedStudent student : students) {
            student.displayInfo(); // Polymorphic method call
            System.out.println("Performance: " + student.getPerformanceLevel());
            System.out.println("----------------------------");
        }
    }
    
    // Main program loop with exception handling
    public void run() {
        System.out.println("Welcome to Enhanced Student Management System!");
        System.out.println("This system demonstrates OOP concepts:");
        System.out.println("- Packages and Imports");
        System.out.println("- Inheritance (Person -> EnhancedStudent -> Specialized Students)");
        System.out.println("- Polymorphism (Method Overriding)");
        System.out.println("- Exception Handling (Custom Exceptions)");
        System.out.println("- Encapsulation (Private Fields, Getters/Setters)");
        
        while (true) {
            try {
                displayMenu();
                int choice = Integer.parseInt(scanner.nextLine());
                
                switch (choice) {
                    case 1:
                        addUndergraduateStudent();
                        break;
                    case 2:
                        addGraduateStudent();
                        break;
                    case 3:
                        searchStudent();
                        break;
                    case 4:
                        displayStudentsByDepartment();
                        break;
                    case 5:
                        displayStudentsByGrade();
                        break;
                    case 6:
                        displayScholarshipEligibleStudents();
                        break;
                    case 7:
                        displayPhDEligibleStudents();
                        break;
                    case 8:
                        updateStudentMarks();
                        break;
                    case 9:
                        displayAllStudents();
                        break;
                    case 10:
                        displayStatistics();
                        break;
                    case 11:
                        removeStudent();
                        break;
                    case 12:
                        System.out.println("Thank you for using Enhanced Student Management System!");
                        System.out.println("Total students managed: " + EnhancedStudent.getTotalStudents());
                        scanner.close();
                        return;
                    default:
                        System.out.println("Invalid choice. Please enter a number between 1-12.");
                }
            } catch (NumberFormatException e) {
                System.err.println("Invalid input. Please enter a valid number.");
            } catch (Exception e) {
                System.err.println("Unexpected error: " + e.getMessage());
                System.err.println("Please try again.");
            }
        }
    }
    
    // Main method
    public static void main(String[] args) {
        EnhancedStudentManagementSystem system = new EnhancedStudentManagementSystem();
        system.run();
    }
}
