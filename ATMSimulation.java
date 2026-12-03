import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;

// 1. Transaction Class
class Transaction {
    private final String type;
    private final double amount;
    private final double balanceAfter;
    private final String timestamp;

    public Transaction(String type, double amount, double balanceAfter) {
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        this.timestamp = LocalDateTime.now().format(formatter);
    }

    @Override
    public String toString() {
        return String.format("[%s] %-10s : ₹%-10.2f | Balance: ₹%.2f", 
                             timestamp, type, amount, balanceAfter);
    }
}

// 2. BankAccount Class
class BankAccount {
    private final String accountNumber;
    private final String accountHolderName;
    private final int pin;
    private double balance;

    // Collection 1: ArrayList to store all transactions
    private final List<Transaction> transactionHistory;
    
    // Collection 2: Queue to store the last 5 transactions for Mini Statement
    private final Queue<Transaction> miniStatementQueue;
    private static final int MINI_STATEMENT_LIMIT = 5;

    public BankAccount(String accountNumber, String accountHolderName, int pin, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.pin = pin;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
        this.miniStatementQueue = new LinkedList<>();

        if (initialBalance > 0) {
            recordTransaction("OPENING", initialBalance);
        }
    }

    public boolean validatePin(int enteredPin) {
        return this.pin == enteredPin;
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount. Deposit must be greater than zero.");
            return;
        }
        balance += amount;
        recordTransaction("DEPOSIT", amount);
        System.out.printf("Successfully deposited ₹%.2f. Current Balance: ₹%.2f%n", amount, balance);
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount. Withdrawal must be greater than zero.");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient funds! Transaction declined.");
            return;
        }
        balance -= amount;
        recordTransaction("WITHDRAW", amount);
        System.out.printf("Please collect your cash: ₹%.2f. Remaining Balance: ₹%.2f%n", amount, balance);
    }

    private void recordTransaction(String type, double amount) {
        Transaction tx = new Transaction(type, amount, balance);
        
        // Add to full history (ArrayList)
        transactionHistory.add(tx);

        // Maintain fixed size of 5 in Queue for Mini Statement
        if (miniStatementQueue.size() == MINI_STATEMENT_LIMIT) {
            miniStatementQueue.poll(); // Removes oldest transaction from the front
        }
        miniStatementQueue.offer(tx); // Adds newest transaction to the rear
    }

    public void printMiniStatement() {
        System.out.println("\n--- MINI STATEMENT (Last " + MINI_STATEMENT_LIMIT + " Transactions) ---");
        if (miniStatementQueue.isEmpty()) {
            System.out.println("No recent transactions.");
        } else {
            for (Transaction tx : miniStatementQueue) {
                System.out.println(tx);
            }
        }
        System.out.println("--------------------------------------------------");
    }

    public void printTransactionHistory() {
        System.out.println("\n--- FULL TRANSACTION HISTORY ---");
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions recorded.");
        } else {
            for (Transaction tx : transactionHistory) {
                System.out.println(tx);
            }
        }
        System.out.println("--------------------------------");
    }
}

// 3. ATM Class
class ATM {
    private final BankAccount currentAccount;
    private final Scanner scanner;

    public ATM(BankAccount account) {
        this.currentAccount = account;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("=================================");
        System.out.println("       WELCOME TO THE ATM        ");
        System.out.println("=================================");

        if (!authenticateUser()) {
            System.out.println("Too many failed attempts. Card blocked temporarily.");
            return;
        }

        boolean sessionActive = true;
        while (sessionActive) {
            displayMenu();
            System.out.print("Choose an option: ");
            
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // Clear invalid input
                continue;
            }

            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    System.out.printf("Current Balance: ₹%.2f%n", currentAccount.getBalance());
                    break;
                case 2:
                    System.out.print("Enter amount to deposit: ₹");
                    double depositAmt = scanner.nextDouble();
                    currentAccount.deposit(depositAmt);
                    break;
                case 3:
                    System.out.print("Enter amount to withdraw: ₹");
                    double withdrawAmt = scanner.nextDouble();
                    currentAccount.withdraw(withdrawAmt);
                    break;
                case 4:
                    currentAccount.printMiniStatement();
                    break;
                case 5:
                    currentAccount.printTransactionHistory();
                    break;
                case 6:
                    System.out.println("Thank you for banking with us, " + currentAccount.getAccountHolderName() + "!");
                    sessionActive = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private boolean authenticateUser() {
        int attempts = 3;
        while (attempts > 0) {
            System.out.print("Enter your 4-digit PIN: ");
            if (scanner.hasNextInt()) {
                int enteredPin = scanner.nextInt();
                if (currentAccount.validatePin(enteredPin)) {
                    System.out.println("\nPIN verified. Hello, " + currentAccount.getAccountHolderName() + "!");
                    return true;
                }
            } else {
                scanner.next(); // Clear invalid input
            }
            attempts--;
            System.out.println("Incorrect PIN. Attempts remaining: " + attempts);
        }
        return false;
    }

    private void displayMenu() {
        System.out.println("\n--- ATM MENU ---");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Mini Statement");
        System.out.println("5. Full Transaction History");
        System.out.println("6. Exit");
    }
}

// Main Execution Class
public class ATMSimulation {
    public static void main(String[] args) {
        // Sample Account: Account No, Name, PIN (1234), Initial Balance (₹10,000)
        BankAccount userAccount = new BankAccount("ACC987654321", "Arjun Sharma", 1234, 10000.00);
        
        ATM atm = new ATM(userAccount);
        atm.start();
    }
}
