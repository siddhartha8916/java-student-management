package edu.university.students;

/**
 * Abstract base class for all students
 * Demonstrates inheritance and polymorphism
 */
public abstract class Person {
    protected String name;
    protected int id;
    protected String email;
    protected String phoneNumber;
    
    // Constructor
    public Person(String name, int id, String email, String phoneNumber) {
        this.name = name;
        this.id = id;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }
    
    // Getters
    public String getName() {
        return name;
    }
    
    public int getId() {
        return id;
    }
    
    public String getEmail() {
        return email;
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
    
    // Setters
    public void setEmail(String email) {
        this.email = email;
    }
    
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    
    // Abstract methods - must be implemented by subclasses
    public abstract void displayInfo();
    public abstract String getRole();
    
    // Polymorphic method - can be overridden
    public String getContactInfo() {
        return "Email: " + email + ", Phone: " + phoneNumber;
    }
    
    @Override
    public String toString() {
        return getRole() + ": " + name + " (ID: " + id + ")";
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Person person = (Person) obj;
        return id == person.id;
    }
    
    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}
