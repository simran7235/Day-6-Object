import java.util.ArrayList;

// CartItem class
class CartItem {
    String itemName;
    double price;
    int quantity;

    // Constructor
    CartItem(String itemName, double price, int quantity) {
        this.itemName = itemName;
        this.price = price;
        this.quantity = quantity;
    }

    // Method to calculate cost of this item
    double getCost() {
        return price * quantity;
    }

    // Method to display item details
    void displayItem() {
        System.out.println(itemName + " (x" + quantity + ") - " + getCost());
    }
}

// ShoppingCart class to manage multiple items
class ShoppingCart {
    ArrayList<CartItem> items = new ArrayList<>();

    // Add an item
    void addItem(String name, double price, int quantity) {
        CartItem newItem = new CartItem(name, price, quantity);
        items.add(newItem);
        System.out.println(name + " added to cart.");
    }

    // Remove an item by name
    void removeItem(String name) {
        boolean removed = false;
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).itemName.equalsIgnoreCase(name)) {
                items.remove(i);
                System.out.println(name + " removed from cart.");
                removed = true;
                break;
            }
        }
        if (!removed) {
            System.out.println(name + " not found in cart.");
        }
    }

    // Display total cost
    void displayTotal() {
        double total = 0;
        System.out.println("\nCart Items:");
        for (CartItem item : items) {
            item.displayItem();
            total += item.getCost();
        }
        System.out.println("Total Cost: " + total);
    }
}

// Main class
public class ShoppingCartDemo {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();

        // Add items
        cart.addItem("Notebook", 50.0, 2);
        cart.addItem("Pen", 10.0, 5);
        cart.addItem("Headphones", 1200.0, 1);

        // Display total
        cart.displayTotal();

        // Remove an item
        cart.removeItem("Pen");

        // Display updated cart
        cart.displayTotal();
    }
}
