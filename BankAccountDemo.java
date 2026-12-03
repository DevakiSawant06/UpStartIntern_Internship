import java.util.ArrayList;
import java.util.List;

// Custom Exception
class InsufficientFundsException extends Exception {

    public InsufficientFundsException(String message) {
        super(message);
    }
}

// Bank Account Class
class BankAccount {

    private String accountHolder;
    private double balance;

    private List<String> transactions;

    // Constructor
    public BankAccount(String accountHolder, double balance) {

        this.accountHolder = accountHolder;
        this.balance = balance;

        transactions = new ArrayList<>();

        transactions.add("Account opened with balance: Rs. " + balance);
    }

    // Deposit Method
    public void deposit(double amount) {

        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }

        balance += amount;

        transactions.add("Deposited: Rs. " + amount);

        System.out.println("Deposit successful: Rs. " + amount);
    }

    // Withdraw Method
    public void withdraw(double amount)
            throws InsufficientFundsException {

        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }

        if (amount > balance) {

            throw new InsufficientFundsException(
                    "Insufficient funds! Available balance: Rs. " + balance
            );
        }

        balance -= amount;

        transactions.add("Withdrawn: Rs. " + amount);

        System.out.println("Withdrawal successful: Rs. " + amount);
    }

    // Balance Method
    public double getBalance() {
        return balance;
    }

    // Print Transaction History
    public void printTransactions() {

        System.out.println("\nTransaction History:");

        for (String transaction : transactions) {
            System.out.println(transaction);
        }
    }
}

// Driver Class
public class BankAccountDemo {

    public static void main(String[] args) {

        // Create Bank Account
        BankAccount account = new BankAccount("Raj", 5000);

        System.out.println("Account Holder: Raj");
        System.out.println("Initial Balance: Rs. " + account.getBalance());

        // Deposit Money
        account.deposit(2000);

        // Successful Withdrawal
        try {

            account.withdraw(1500);

        } catch (InsufficientFundsException e) {

            System.out.println(e.getMessage());
        }

        // Withdrawal with Insufficient Funds
        try {

            account.withdraw(6000);

        } catch (InsufficientFundsException e) {

            System.out.println("Transaction Failed: " + e.getMessage());
        }

        // Display Final Balance
        System.out.println("\nFinal Balance: Rs. " + account.getBalance());

        // Display Transaction History
        account.printTransactions();
    }
}