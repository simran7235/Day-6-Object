// MobilePhone class with attributes and method
class MobilePhone {
    // Attributes
    String brand;
    String model;
    double price;

    // Constructor to initialize mobile phone details
    MobilePhone(String brand, String model, double price) {
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    // Method to display phone details
    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
    }
}

// Main class
public class MobilePhoneDemo {
    public static void main(String[] args) {
        // Create MobilePhone objects
        MobilePhone m1 = new MobilePhone("Samsung", "Galaxy S24", 85000.0);
        MobilePhone m2 = new MobilePhone("Apple", "iPhone 15", 120000.0);

        // Display details of phones
        System.out.println("Mobile Phone 1 Details:");
        m1.displayDetails();

        System.out.println("\nMobile Phone 2 Details:");
        m2.displayDetails();
    }
}
