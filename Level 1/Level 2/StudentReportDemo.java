// Student class with attributes and methods
class Student {
    // Attributes
    String name;
    int rollNumber;
    double marks;

    // Constructor to initialize student details
    Student(String name, int rollNumber, double marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    // Method to calculate grade based on marks
    char calculateGrade() {
        if (marks >= 90) {
            return 'A';
        } else if (marks >= 75) {
            return 'B';
        } else if (marks >= 50) {
            return 'C';
        } else {
            return 'F'; // Fail
        }
    }

    // Method to display student details
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + calculateGrade());
    }
}

// Main class
public class StudentReportDemo {
    public static void main(String[] args) {
        // Create Student objects
        Student s1 = new Student("Simran", 101, 92.5);
        Student s2 = new Student("Raghav", 102, 74.0);
        Student s3 = new Student("Swati", 103, 45.0);

        // Display details
        System.out.println("Student 1 Report:");
        s1.displayDetails();

        System.out.println("\nStudent 2 Report:");
        s2.displayDetails();

        System.out.println("\nStudent 3 Report:");
        s3.displayDetails();
    }
}
