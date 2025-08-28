import edu.university.students.*;
import edu.university.exceptions.*;

/**
 * Demonstration class showing OOP concepts in action
 * This class provides examples of all the key concepts without user interaction
 */
public class ConceptDemo {
    
    public static void main(String[] args) {
        System.out.println("=== OOP Concepts Demonstration ===\n");
        
        // Create database
        EnhancedStudentDatabase database = new EnhancedStudentDatabase();
        
        demonstrateInheritance();
        demonstratePolymorphism(database);
        demonstrateExceptionHandling(database);
        demonstrateEncapsulation();
        
        System.out.println("\n=== Demo Complete ===");
        System.out.println("Total students created during demo: " + EnhancedStudent.getTotalStudents());
    }
    
    /**
     * Demonstrates inheritance concept
     */
    private static void demonstrateInheritance() {
        System.out.println("1. INHERITANCE DEMONSTRATION");
        System.out.println("============================");
        
        try {
            // Create different types of students
            int[] marks = {85, 90, 78, 88, 82};
            
            UndergraduateStudent undergrad = new UndergraduateStudent(
                "Alice Johnson", 1001, "alice@university.edu", "123-456-7890",
                "Computer Science", 6, marks, "Software Engineering", "Data Science"
            );
            
            GraduateStudent grad = new GraduateStudent(
                "Bob Smith", 2001, "bob@university.edu", "098-765-4321",
                "Computer Science", 2, marks, "AI in Healthcare", "Dr. Wilson"
            );
            
            System.out.println("Undergraduate Student:");
            System.out.println("- Name: " + undergrad.getName());
            System.out.println("- Role: " + undergrad.getRole()); // Inherited and overridden
            System.out.println("- Major: " + undergrad.getMajor()); // Specific to undergraduate
            System.out.println("- Contact: " + undergrad.getContactInfo()); // Inherited and overridden
            
            System.out.println("\nGraduate Student:");
            System.out.println("- Name: " + grad.getName());
            System.out.println("- Role: " + grad.getRole()); // Inherited and overridden
            System.out.println("- Thesis: " + grad.getThesisTitle()); // Specific to graduate
            System.out.println("- GPA: " + grad.getGpa()); // Specific to graduate
            
            System.out.println("\nInheritance Benefits:");
            System.out.println("- Both inherit from Person: name, id, email, phone");
            System.out.println("- Both inherit from EnhancedStudent: marks, grade calculation");
            System.out.println("- Each adds specific attributes and behaviors");
            
        } catch (InvalidMarksException e) {
            System.err.println("Error in inheritance demo: " + e.getMessage());
        }
        
        System.out.println("\n" + "=".repeat(50) + "\n");
    }
    
    /**
     * Demonstrates polymorphism concept
     */
    private static void demonstratePolymorphism(EnhancedStudentDatabase database) {
        System.out.println("2. POLYMORPHISM DEMONSTRATION");
        System.out.println("=============================");
        
        try {
            // Create students of different types
            int[] marks1 = {92, 88, 90, 85, 87};
            int[] marks2 = {78, 82, 75, 80, 79};
            
            UndergraduateStudent student1 = new UndergraduateStudent(
                "Charlie Brown", 1002, "charlie@university.edu", "111-222-3333",
                "Physics", 4, marks1, "Theoretical Physics", null
            );
            
            GraduateStudent student2 = new GraduateStudent(
                "Diana Prince", 2002, "diana@university.edu", "444-555-6666",
                "Physics", 3, marks2, "Quantum Computing", "Dr. Einstein"
            );
            
            database.addStudent(student1);
            database.addStudent(student2);
            
            // Store in common reference type (polymorphism)
            EnhancedStudent[] students = {student1, student2};
            
            System.out.println("Polymorphic method calls (same method, different behavior):\n");
            
            for (int i = 0; i < students.length; i++) {
                EnhancedStudent student = students[i];
                System.out.println("Student " + (i + 1) + ":");
                
                // These method calls demonstrate polymorphism
                // Same method name, but different implementations are called
                System.out.println("- Role: " + student.getRole());
                System.out.println("- Performance: " + student.getPerformanceLevel());
                System.out.println("- Eligible for promotion: " + student.isEligibleForPromotion());
                
                // Runtime type checking and casting
                if (student instanceof UndergraduateStudent) {
                    UndergraduateStudent undergrad = (UndergraduateStudent) student;
                    System.out.println("- Academic Standing: " + undergrad.getAcademicStanding());
                    System.out.println("- Can Graduate: " + undergrad.canGraduate());
                } else if (student instanceof GraduateStudent) {
                    GraduateStudent grad = (GraduateStudent) student;
                    System.out.println("- PhD Eligible: " + grad.isEligibleForPhD());
                    System.out.println("- GPA: " + String.format("%.2f", grad.getGpa()));
                }
                System.out.println();
            }
            
            System.out.println("Polymorphism Benefits:");
            System.out.println("- Same interface, different implementations");
            System.out.println("- Code can work with different types uniformly");
            System.out.println("- Runtime method resolution (dynamic dispatch)");
            
        } catch (Exception e) {
            System.err.println("Error in polymorphism demo: " + e.getMessage());
        }
        
        System.out.println("\n" + "=".repeat(50) + "\n");
    }
    
    /**
     * Demonstrates exception handling concept
     */
    private static void demonstrateExceptionHandling(EnhancedStudentDatabase database) {
        System.out.println("3. EXCEPTION HANDLING DEMONSTRATION");
        System.out.println("===================================");
        
        // Demonstrate different exception types
        
        // 1. Invalid Marks Exception
        System.out.println("Testing InvalidMarksException:");
        try {
            int[] invalidMarks = {95, 110, 85, -5, 90}; // Invalid marks
            new UndergraduateStudent(
                "Invalid Student", 9999, "invalid@test.com", "000-000-0000",
                "Test", 1, invalidMarks, "Test", null
            );
        } catch (InvalidMarksException e) {
            System.out.println("✓ Caught InvalidMarksException:");
            System.out.println("  - Message: " + e.getMessage());
            System.out.println("  - Error Code: " + e.getErrorCode());
            System.out.println("  - Invalid Mark: " + e.getInvalidMark());
            System.out.println("  - Subject Index: " + e.getSubjectIndex());
        }
        
        // 2. Duplicate Student Exception
        System.out.println("\nTesting DuplicateStudentException:");
        try {
            int[] validMarks = {80, 85, 90, 75, 88};
            
            // Add first student
            UndergraduateStudent student1 = new UndergraduateStudent(
                "John Doe", 5000, "john1@test.com", "111-111-1111",
                "Engineering", 2, validMarks, "Mechanical", null
            );
            database.addStudent(student1);
            System.out.println("✓ First student added successfully");
            
            // Try to add duplicate
            UndergraduateStudent student2 = new UndergraduateStudent(
                "Jane Doe", 5000, "jane@test.com", "222-222-2222", // Same roll number!
                "Engineering", 3, validMarks, "Civil", null
            );
            database.addStudent(student2);
            
        } catch (DuplicateStudentException e) {
            System.out.println("✓ Caught DuplicateStudentException:");
            System.out.println("  - Message: " + e.getMessage());
            System.out.println("  - Error Code: " + e.getErrorCode());
            System.out.println("  - Duplicate Roll Number: " + e.getRollNumber());
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
        }
        
        // 3. Multiple exception handling
        System.out.println("\nTesting multiple exception handling:");
        try {
            // This could throw either InvalidMarksException or DuplicateStudentException
            testStudentCreation(database, "Test Student", 1002, new int[]{75, 80, 85, 90, 95});
            
        } catch (InvalidMarksException e) {
            System.out.println("Handled InvalidMarksException: " + e.getMessage());
        } catch (DuplicateStudentException e) {
            System.out.println("Handled DuplicateStudentException: " + e.getMessage());
        } catch (DatabaseFullException e) {
            System.out.println("Handled DatabaseFullException: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Handled unexpected exception: " + e.getMessage());
        }
        
        System.out.println("\nException Handling Benefits:");
        System.out.println("- Graceful error handling instead of crashes");
        System.out.println("- Specific error information for different problems");
        System.out.println("- Separation of error handling from business logic");
        System.out.println("- Hierarchical exception handling");
        
        System.out.println("\n" + "=".repeat(50) + "\n");
    }
    
    /**
     * Helper method for exception testing
     */
    private static void testStudentCreation(EnhancedStudentDatabase database, String name, 
                                          int rollNumber, int[] marks) 
                                          throws InvalidMarksException, DuplicateStudentException, DatabaseFullException {
        UndergraduateStudent student = new UndergraduateStudent(
            name, rollNumber, "test@test.com", "000-000-0000",
            "Test Department", 1, marks, "Test Major", null
        );
        database.addStudent(student);
        System.out.println("✓ Student created and added successfully: " + name);
    }
    
    /**
     * Demonstrates encapsulation concept
     */
    private static void demonstrateEncapsulation() {
        System.out.println("4. ENCAPSULATION DEMONSTRATION");
        System.out.println("==============================");
        
        try {
            int[] marks = {88, 92, 85, 90, 87};
            UndergraduateStudent student = new UndergraduateStudent(
                "Emma Watson", 3001, "emma@university.edu", "555-123-4567",
                "Literature", 5, marks, "English Literature", "Creative Writing"
            );
            
            System.out.println("Data Protection through Encapsulation:");
            
            // 1. Private fields - cannot access directly
            System.out.println("1. Private Fields:");
            System.out.println("   - Cannot access student.name directly (private)");
            System.out.println("   - Must use getName(): " + student.getName());
            
            // 2. Controlled access through getters
            System.out.println("\n2. Controlled Access:");
            System.out.println("   - Roll Number (read-only): " + student.getRollNumber());
            System.out.println("   - Percentage (calculated): " + String.format("%.2f%%", student.getPercentage()));
            System.out.println("   - Grade (derived): " + student.getGrade());
            
            // 3. Defensive copying
            System.out.println("\n3. Defensive Copying:");
            int[] retrievedMarks = student.getMarks();
            System.out.print("   - Original marks: ");
            for (int mark : retrievedMarks) {
                System.out.print(mark + " ");
            }
            
            // Try to modify the returned array
            retrievedMarks[0] = 0; // This won't affect the original data
            
            int[] marksAgain = student.getMarks();
            System.out.print("\n   - After external modification attempt: ");
            for (int mark : marksAgain) {
                System.out.print(mark + " ");
            }
            System.out.println("\n   - Original data protected!");
            
            // 4. Validation in setters
            System.out.println("\n4. Validation in Setters:");
            try {
                student.setEmail("invalid-email"); // Still works (basic validation)
                System.out.println("   - Email updated: " + student.getEmail());
                
                student.setSemester(10); // Works
                System.out.println("   - Semester updated: " + student.getSemester());
                
                // Try updating marks with validation
                int[] newMarks = {95, 88, 92, 105, 90}; // One invalid mark
                student.updateMarks(newMarks);
                
            } catch (InvalidMarksException e) {
                System.out.println("   ✓ Validation caught invalid marks: " + e.getMessage());
            }
            
            System.out.println("\nEncapsulation Benefits:");
            System.out.println("- Data integrity protection");
            System.out.println("- Controlled access to internal state");
            System.out.println("- Validation of input data");
            System.out.println("- Implementation hiding");
            System.out.println("- Defensive programming practices");
            
        } catch (Exception e) {
            System.err.println("Error in encapsulation demo: " + e.getMessage());
        }
        
        System.out.println("\n" + "=".repeat(50) + "\n");
    }
}
