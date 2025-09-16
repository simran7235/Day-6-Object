// Employee class with attributes and method
class Employee {
    // Attributes (data members)
    String name;
    int id;
    double salary;

    // Constructor to initialize employee details
    Employee(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    // Method to display employee details
    void displayDetails() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Employee Salary: " + salary);
    }
}

// Main class
public class EmployeeDemo {
    public static void main(String[] args) {
        // Create employee objects
        Employee e1 = new Employee("Simran", 101, 45000.50);
        Employee e2 = new Employee("Raghav", 102, 55000.75);

        // Display employee details
        System.out.println("Details of Employee 1:");
        e1.displayDetails();

        System.out.println("\nDetails of Employee 2:");
        e2.displayDetails();
    }
}
