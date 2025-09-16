// Book class with attributes and method
class Book {
    // Attributes
    String title;
    String author;
    double price;

    // Constructor to initialize book details
    Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // Method to display book details
    void displayDetails() {
        System.out.println("Book Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
    }
}

// Main class
public class BookDemo {
    public static void main(String[] args) {
        // Create book objects
        Book b1 = new Book("Java Programming", "James Gosling", 550.75);
        Book b2 = new Book("Effective Java", "Joshua Bloch", 750.50);

        // Display details of books
        System.out.println("Book 1 Details:");
        b1.displayDetails();

        System.out.println("\nBook 2 Details:");
        b2.displayDetails();
    }
}
