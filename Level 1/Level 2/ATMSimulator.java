// BankAccount class with attributes and methods
class BankAccount {
    // Attributes
    String accountHolder;
    int accountNumber;
    double balance;

    // Constructor to initialize account details
    BankAccount(String accountHolder, int accountNumber, double balance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Method to deposit money
    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Deposit amount must be positive!");
        }
    }

    // Method to withdraw money
    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }

    // Method to display current balance
    void displayBalance() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Current Balance: " + balance);
    }
}

// Main class
public class ATMSimulator {
    public static void main(String[] args) {
        // Create a bank account object
        BankAccount account1 = new BankAccount("Simran", 12345, 5000.0);

        // Display initial balance
        account1.displayBalance();

        System.out.println("\nPerforming Transactions...");
        account1.deposit(2000); // Deposit
        account1.withdraw(1500); // Withdraw
        account1.withdraw(6000); // Withdraw (should fail)

        // Display final balance
        System.out.println("\nFinal Account Details:");
        account1.displayBalance();
    }
}
