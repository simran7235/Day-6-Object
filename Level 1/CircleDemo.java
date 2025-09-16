// Circle class with attribute and methods
class Circle {
    // Attribute
    double radius;

    // Constructor to initialize radius
    Circle(double radius) {
        this.radius = radius;
    }

    // Method to calculate area
    double calculateArea() {
        return Math.PI * radius * radius;
    }

    // Method to calculate circumference
    double calculateCircumference() {
        return 2 * Math.PI * radius;
    }

    // Method to display area and circumference
    void display() {
        System.out.println("Radius: " + radius);
        System.out.println("Area of Circle: " + calculateArea());
        System.out.println("Circumference of Circle: " + calculateCircumference());
    }
}

// Main class
public class CircleDemo {
    public static void main(String[] args) {
        // Create Circle object
        Circle c1 = new Circle(7.0);

        // Display details
        c1.display();
    }
}
