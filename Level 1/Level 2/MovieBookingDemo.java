// MovieTicket class
class MovieTicket {
    // Attributes
    String movieName;
    int seatNumber;
    double price;

    // Constructor
    MovieTicket(String movieName) {
        this.movieName = movieName;
        this.seatNumber = -1; // not booked yet
        this.price = 0.0;
    }

    // Method to book a ticket
    void bookTicket(int seatNumber, double price) {
        if (this.seatNumber == -1) { // if not already booked
            this.seatNumber = seatNumber;
            this.price = price;
            System.out.println("Ticket booked successfully!");
        } else {
            System.out.println("Seat already booked!");
        }
    }

    // Method to display ticket details
    void displayTicket() {
        if (seatNumber != -1) {
            System.out.println("Movie: " + movieName);
            System.out.println("Seat Number: " + seatNumber);
            System.out.println("Price: " + price);
        } else {
            System.out.println("No ticket booked for movie: " + movieName);
        }
    }
}

// Main class
public class MovieBookingDemo {
    public static void main(String[] args) {
        // Create movie ticket objects
        MovieTicket t1 = new MovieTicket("Avengers: Endgame");
        MovieTicket t2 = new MovieTicket("Inception");

        // Try booking tickets
        t1.bookTicket(12, 250.0);
        t2.bookTicket(8, 200.0);

        // Display ticket details
        System.out.println("\nTicket 1 Details:");
        t1.displayTicket();

        System.out.println("\nTicket 2 Details:");
        t2.displayTicket();

        // Try re-booking the same seat
        System.out.println("\nTrying to book again for Ticket 1:");
        t1.bookTicket(15, 300.0);
    }
}
