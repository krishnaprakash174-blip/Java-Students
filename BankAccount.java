public class BankAccount {
    private String accountNumber;
    private String accountHolderName;
    private double balance; // Private to enforce encapsulation

    public BankAccount(String accountNumber, String accountHolderName, double initialDeposit) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        if (initialDeposit >= 0) {
            this.balance = initialDeposit;
        } else {
            this.balance = 0.0;
            System.out.println("Initial deposit cannot be negative. Balance set to 0.0.");
        }
    }

    // Public getters to access private fields safely
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    // Check balance
    public double getBalance() {
        return balance;
    }

    // Deposit money
    public boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited ₹" + amount + " into " + accountNumber);
            return true;
        } else {
            System.out.println("Invalid deposit amount. Must be greater than zero.");
            return false;
        }
    }

    // Withdraw money
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount. Must be greater than zero.");
            return false;
        } else if (amount > balance) {
            System.out.println("Insufficient funds in account " + accountNumber + ".");
            return false;
        } else {
            balance -= amount;
            System.out.println("Withdrew ₹" + amount + " from " + accountNumber);
            return true;
        }
    }

    // Transfer money to another account
    public boolean transfer(BankAccount targetAccount, double amount) {
        if (targetAccount == null) {
            System.out.println("Target account does not exist.");
            return false;
        }
        if (this.accountNumber.equals(targetAccount.getAccountNumber())) {
            System.out.println("Cannot transfer money to the same account.");
            return false;
        }

        // Withdraw from current account and deposit into target account
        if (this.withdraw(amount)) {
            targetAccount.deposit(amount);
            System.out.println("Transfer of ₹" + amount + " from " + this.accountNumber + " to " + targetAccount.getAccountNumber() + " successful.");
            return true;
        } else {
            System.out.println("Transfer failed.");
            return false;
        }
    }

    @Override
    public String toString() {
        return "Account Number: " + accountNumber + " | Holder: " + accountHolderName + " | Balance: ₹" + balance;
    }
}
