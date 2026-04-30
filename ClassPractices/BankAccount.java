package ClassPractices;
public class BankAccount {
    // Private field
    private double balance;
    // Constructor
    public BankAccount(double balance) {
        this.balance = balance;
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(amount + " deposited.");
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }
    // Withdraw method
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println(amount + " withdrawn.");
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }

    // Accessor method
    public double getBalance() {
        return balance;
    }

    // Main method to test the class
    public static void main(String[] args) {

        BankAccount account = new BankAccount(1000.0);

        System.out.println("Initial Balance: " + account.getBalance());

        account.deposit(500);
        System.out.println("Balance after deposit: " + account.getBalance());

        account.withdraw(300);
        System.out.println("Balance after withdrawal: " + account.getBalance());

        account.withdraw(1500); // should not be allowed
        System.out.println("Final Balance: " + account.getBalance());
    }
}