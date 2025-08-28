import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

/**
 * Student class representing individual student data and operations
 */
class Student {
    private String name;
    private int rollNumber;
    private int[] marks;
    private double percentage;
    private char grade;

    // Constructor
    public Student(String name, int rollNumber, int[] marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks.clone(); // Create a copy to avoid external modification
        calculateGrade();
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public int[] getMarks() {
        return marks.clone(); // Return a copy to maintain encapsulation
    }

    public double getPercentage() {
        return percentage;
    }

    public char getGrade() {
        return grade;
    }

    // Calculate percentage and grade
    private void calculateGrade() {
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

    // Display student information
    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.print("Marks: ");
        for (int mark : marks) {
            System.out.print(mark + " ");
        }
        System.out.printf("\nPercentage: %.2f%%\n", percentage);
        System.out.println("Grade: " + grade);
    }
}

/**
 * StudentDatabase class for managing collection of students
 */
class StudentDatabase {
    private List<Student> students;
    private static final int MAX_STUDENTS = 100;

    public StudentDatabase() {
        students = new ArrayList<>();
    }

    // Add a student to the database
    public boolean addStudent(Student student) {
        if (students.size() >= MAX_STUDENTS) {
            return false;
        }
        
        // Check for duplicate roll numbers
        if (findStudentByRollNumber(student.getRollNumber()) != null) {
            System.out.println("Student with roll number " + student.getRollNumber() + " already exists!");
            return false;
        }
        
        students.add(student);
        return true;
    }

    // Find student by roll number
    public Student findStudentByRollNumber(int rollNumber) {
        for (Student student : students) {
            if (student.getRollNumber() == rollNumber) {
                return student;
            }
        }
        return null;
    }

    // Get students with grade equal or above specified grade
    public List<Student> getStudentsByMinGrade(char minGrade) {
        List<Student> result = new ArrayList<>();
        for (Student student : students) {
            if (student.getGrade() <= minGrade) {
                result.add(student);
            }
        }
        return result;
    }

    // Get all students
    public List<Student> getAllStudents() {
        return new ArrayList<>(students); // Return a copy
    }

    // Get total number of students
    public int getStudentCount() {
        return students.size();
    }

    // Check if database is full
    public boolean isFull() {
        return students.size() >= MAX_STUDENTS;
    }
}

/**
 * StudentManagementSystem class for handling user interface and operations
 */
class StudentManagementSystem {
    private StudentDatabase database;
    private Scanner scanner;

    public StudentManagementSystem() {
        database = new StudentDatabase();
        scanner = new Scanner(System.in);
    }

    // Display main menu
    private void displayMenu() {
        System.out.println("\n===== Student Management System =====");
        System.out.println("1. Add Student");
        System.out.println("2. Search Student by Roll Number");
        System.out.println("3. Display Students with Grade Above");
        System.out.println("4. Display All Students");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }

    // Add a new student
    private void addStudent() {
        if (database.isFull()) {
            System.out.println("Student limit reached!");
            return;
        }

        try {
            System.out.print("Enter Name: ");
            String name = scanner.next();
            
            System.out.print("Enter Roll Number: ");
            int rollNumber = scanner.nextInt();
            
            System.out.println("Enter marks for 5 subjects:");
            int[] marks = new int[5];
            for (int i = 0; i < 5; i++) {
                System.out.print("Subject " + (i + 1) + ": ");
                marks[i] = scanner.nextInt();
                
                // Validate marks
                if (marks[i] < 0 || marks[i] > 100) {
                    System.out.println("Invalid marks! Please enter marks between 0-100.");
                    i--; // Retry current subject
                }
            }

            Student student = new Student(name, rollNumber, marks);
            if (database.addStudent(student)) {
                System.out.println("Student added successfully!");
            }
        } catch (Exception e) {
            System.out.println("Invalid input! Please try again.");
            scanner.nextLine(); // Clear the buffer
        }
    }

    // Search student by roll number
    private void searchStudent() {
        try {
            System.out.print("Enter roll number to search: ");
            int rollNumber = scanner.nextInt();
            
            Student student = database.findStudentByRollNumber(rollNumber);
            if (student != null) {
                System.out.println("\nStudent Found:");
                student.display();
            } else {
                System.out.println("Student not found!");
            }
        } catch (Exception e) {
            System.out.println("Invalid input! Please enter a valid roll number.");
            scanner.nextLine(); // Clear the buffer
        }
    }

    // Display students with minimum grade
    private void displayStudentsByGrade() {
        try {
            System.out.print("Enter minimum grade to display (A/B/C/D): ");
            char minGrade = scanner.next().toUpperCase().charAt(0);
            
            if (minGrade < 'A' || minGrade > 'D') {
                System.out.println("Invalid grade! Please enter A, B, C, or D.");
                return;
            }

            List<Student> students = database.getStudentsByMinGrade(minGrade);
            if (students.isEmpty()) {
                System.out.println("No students found with grade " + minGrade + " or above.");
            } else {
                System.out.println("\nStudents with grade " + minGrade + " or above:");
                displayStudentList(students);
            }
        } catch (Exception e) {
            System.out.println("Invalid input! Please try again.");
            scanner.nextLine(); // Clear the buffer
        }
    }

    // Display all students
    private void displayAllStudents() {
        List<Student> students = database.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students to display.");
        } else {
            System.out.println("\nAll Students:");
            displayStudentList(students);
        }
    }

    // Helper method to display a list of students
    private void displayStudentList(List<Student> students) {
        for (Student student : students) {
            student.display();
            System.out.println("---------------------");
        }
    }

    // Main program loop
    public void run() {
        System.out.println("Welcome to Student Management System!");
        
        while (true) {
            displayMenu();
            
            try {
                int choice = scanner.nextInt();
                
                switch (choice) {
                    case 1:
                        addStudent();
                        break;
                    case 2:
                        searchStudent();
                        break;
                    case 3:
                        displayStudentsByGrade();
                        break;
                    case 4:
                        displayAllStudents();
                        break;
                    case 5:
                        System.out.println("Exiting... Thank you for using Student Management System!");
                        scanner.close();
                        return;
                    default:
                        System.out.println("Invalid choice. Please enter a number between 1-5.");
                }
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a valid number.");
                scanner.nextLine(); // Clear the buffer
            }
        }
    }
}

/**
 * Main class - Entry point of the application
 */
public class StudentManagement {
    public static void main(String[] args) {
        StudentManagementSystem system = new StudentManagementSystem();
        system.run();
    }
}
