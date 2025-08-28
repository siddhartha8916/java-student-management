package edu.university.students;

import edu.university.exceptions.*;
import java.util.*;

/**
 * Enhanced Student Database with exception handling and polymorphism
 */
public class EnhancedStudentDatabase {
    private List<EnhancedStudent> students;
    private static final int MAX_STUDENTS = 100;
    private Map<String, List<EnhancedStudent>> departmentIndex;
    
    public EnhancedStudentDatabase() {
        students = new ArrayList<>();
        departmentIndex = new HashMap<>();
    }
    
    // Add student with proper exception handling
    public void addStudent(EnhancedStudent student) throws DuplicateStudentException, DatabaseFullException {
        // Check if database is full
        if (students.size() >= MAX_STUDENTS) {
            throw new DatabaseFullException(
                "Cannot add student. Database is full.", 
                students.size(), MAX_STUDENTS);
        }
        
        // Check for duplicate roll numbers
        if (findStudentByRollNumber(student.getRollNumber()) != null) {
            throw new DuplicateStudentException(
                "Student with roll number " + student.getRollNumber() + " already exists!",
                student.getRollNumber());
        }
        
        // Add student
        students.add(student);
        
        // Update department index
        String department = student.getDepartment();
        if (!departmentIndex.containsKey(department)) {
            departmentIndex.put(department, new ArrayList<>());
        }
        departmentIndex.get(department).add(student);
        
        System.out.println("Student added successfully: " + student.getName());
    }
    
    // Find student by roll number
    public EnhancedStudent findStudentByRollNumber(int rollNumber) {
        return students.stream()
                .filter(student -> student.getRollNumber() == rollNumber)
                .findFirst()
                .orElse(null);
    }
    
    // Get students by department
    public List<EnhancedStudent> getStudentsByDepartment(String department) {
        return new ArrayList<>(departmentIndex.getOrDefault(department, new ArrayList<>()));
    }
    
    // Get students by grade (polymorphic behavior)
    public List<EnhancedStudent> getStudentsByMinGrade(char minGrade) {
        List<EnhancedStudent> result = new ArrayList<>();
        for (EnhancedStudent student : students) {
            if (student.getGrade() <= minGrade) {
                result.add(student);
            }
        }
        return result;
    }
    
    // Get students by type (demonstrates polymorphism)
    public List<UndergraduateStudent> getUndergraduateStudents() {
        List<UndergraduateStudent> undergrads = new ArrayList<>();
        for (EnhancedStudent student : students) {
            if (student instanceof UndergraduateStudent) {
                undergrads.add((UndergraduateStudent) student);
            }
        }
        return undergrads;
    }
    
    public List<GraduateStudent> getGraduateStudents() {
        List<GraduateStudent> grads = new ArrayList<>();
        for (EnhancedStudent student : students) {
            if (student instanceof GraduateStudent) {
                grads.add((GraduateStudent) student);
            }
        }
        return grads;
    }
    
    // Get scholarship eligible students
    public List<UndergraduateStudent> getScholarshipEligibleStudents() {
        return getUndergraduateStudents().stream()
                .filter(UndergraduateStudent::isScholarshipEligible)
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }
    
    // Get PhD eligible students
    public List<GraduateStudent> getPhDEligibleStudents() {
        return getGraduateStudents().stream()
                .filter(GraduateStudent::isEligibleForPhD)
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }
    
    // Remove student
    public boolean removeStudent(int rollNumber) {
        EnhancedStudent student = findStudentByRollNumber(rollNumber);
        if (student != null) {
            students.remove(student);
            
            // Update department index
            String department = student.getDepartment();
            List<EnhancedStudent> deptStudents = departmentIndex.get(department);
            if (deptStudents != null) {
                deptStudents.remove(student);
                if (deptStudents.isEmpty()) {
                    departmentIndex.remove(department);
                }
            }
            return true;
        }
        return false;
    }
    
    // Update student marks with exception handling
    public void updateStudentMarks(int rollNumber, int[] newMarks) 
            throws StudentManagementException, InvalidMarksException {
        EnhancedStudent student = findStudentByRollNumber(rollNumber);
        if (student == null) {
            throw new StudentManagementException("Student with roll number " + rollNumber + " not found");
        }
        
        student.updateMarks(newMarks);
        System.out.println("Marks updated successfully for " + student.getName());
    }
    
    // Get all students
    public List<EnhancedStudent> getAllStudents() {
        return new ArrayList<>(students);
    }
    
    // Get statistics
    public Map<String, Object> getStatistics() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalStudents", students.size());
        stats.put("undergraduateCount", getUndergraduateStudents().size());
        stats.put("graduateCount", getGraduateStudents().size());
        stats.put("scholarshipEligible", getScholarshipEligibleStudents().size());
        stats.put("phdEligible", getPhDEligibleStudents().size());
        
        // Average percentage
        double avgPercentage = students.stream()
                .mapToDouble(EnhancedStudent::getPercentage)
                .average()
                .orElse(0.0);
        stats.put("averagePercentage", avgPercentage);
        
        // Department distribution
        Map<String, Integer> deptDistribution = new HashMap<>();
        for (EnhancedStudent student : students) {
            deptDistribution.merge(student.getDepartment(), 1, Integer::sum);
        }
        stats.put("departmentDistribution", deptDistribution);
        
        return stats;
    }
    
    // Check if database is full
    public boolean isFull() {
        return students.size() >= MAX_STUDENTS;
    }
    
    // Get student count
    public int getStudentCount() {
        return students.size();
    }
    
    // Get available departments
    public Set<String> getAvailableDepartments() {
        return new HashSet<>(departmentIndex.keySet());
    }
}
