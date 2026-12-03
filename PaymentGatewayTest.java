import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

// 1. Payment Interface
interface Payment {
    String processPayment(double amount);
}

// 2. Concrete Implementation: UPI Payment
class UpiPayment implements Payment {
    private String upiId;

    public UpiPayment(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public String processPayment(double amount) {
        System.out.println("Initiating UPI payment of ₹" + amount + " via " + upiId + "...");
        return "SUCCESS | Mode: UPI (" + upiId + ") | Amount: ₹" + amount;
    }
}

// 3. Concrete Implementation: Card Payment
class CardPayment implements Payment {
    private String cardNumber;
    private String cardHolderName;

    public CardPayment(String cardNumber, String cardHolderName) {
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
    }

    @Override
    public String processPayment(double amount) {
        // Masking card number for security
        String maskedCard = "XXXX-XXXX-XXXX-" + cardNumber.substring(cardNumber.length() - 4);
        System.out.println("Processing Card payment of ₹" + amount + " for " + cardHolderName + "...");
        return "SUCCESS | Mode: Card (" + maskedCard + ") | Amount: ₹" + amount;
    }
}

// 4. Concrete Implementation: NetBanking Payment
class NetBankingPayment implements Payment {
    private String bankName;
    private String customerId;

    public NetBankingPayment(String bankName, String customerId) {
        this.bankName = bankName;
        this.customerId = customerId;
    }

    @Override
    public String processPayment(double amount) {
        System.out.println("Redirecting to " + bankName + " NetBanking for Customer ID: " + customerId + "...");
        return "SUCCESS | Mode: NetBanking (" + bankName + ") | Amount: ₹" + amount;
    }
}

// 5. Payment Gateway Processor (Handles Runtime Polymorphism & History)
class PaymentGateway {
    private List<String> transactionHistory;
    private DateTimeFormatter formatter;

    public PaymentGateway() {
        this.transactionHistory = new ArrayList<>();
        this.formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    }

    // Runtime Polymorphism: Accepts any class that implements the Payment interface
    public void executeTransaction(Payment paymentMethod, double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount. Transaction aborted.");
            return;
        }
        
        String receipt = paymentMethod.processPayment(amount);
        String timestamp = LocalDateTime.now().format(formatter);
        
        // Store formatted record in ArrayList
        transactionHistory.add("[" + timestamp + "] " + receipt);
        System.out.println("Transaction Completed!\n");
    }

    public void printTransactionHistory() {
        System.out.println("========== TRANSACTION HISTORY ==========");
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            for (String record : transactionHistory) {
                System.out.println(record);
            }
        }
        System.out.println("=========================================");
    }
}

// 6. Main Class to Test the Implementation
public class PaymentGatewayTest {
    public static void main(String[] args) {
        PaymentGateway gateway = new PaymentGateway();

        // Using Payment interface reference for different implementations (Runtime Polymorphism)
        Payment upi = new UpiPayment("arjun@okicici");
        Payment card = new CardPayment("4532123456789012", "Arjun Kumar");
        Payment netBanking = new NetBankingPayment("HDFC Bank", "CUST998877");

        // Processing payments
        gateway.executeTransaction(upi, 450.00);
        gateway.executeTransaction(card, 2999.50);
        gateway.executeTransaction(netBanking, 12500.00);

        // Displaying all stored transactions from ArrayList
        gateway.printTransactionHistory();
    }
}
