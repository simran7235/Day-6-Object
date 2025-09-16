// Item class with attributes and methods
class Item {
    // Attributes
    int itemCode;
    String itemName;
    double price;

    // Constructor to initialize item details
    Item(int itemCode, String itemName, double price) {
        this.itemCode = itemCode;
        this.itemName = itemName;
        this.price = price;
    }

    // Method to calculate total cost for given quantity
    double calculateTotalCost(int quantity) {
        return price * quantity;
    }

    // Method to display item details
    void displayDetails() {
        System.out.println("Item Code: " + itemCode);
        System.out.println("Item Name: " + itemName);
        System.out.println("Price per Item: " + price);
    }
}

// Main class
public class InventoryDemo {
    public static void main(String[] args) {
        // Create Item objects
        Item i1 = new Item(101, "Notebook", 50.0);
        Item i2 = new Item(102, "Pen", 10.0);

        // Display details and total cost
        System.out.println("Item 1 Details:");
        i1.displayDetails();
        System.out.println("Total Cost for 5 Notebooks: " + i1.calculateTotalCost(5));

        System.out.println("\nItem 2 Details:");
        i2.displayDetails();
        System.out.println("Total Cost for 10 Pens: " + i2.calculateTotalCost(10));
    }
}
