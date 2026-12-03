import java.util.ArrayList;

// 1. Product Class
class Product {
    private int id;
    private String name;
    private double price;

    public Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return id + " - " + name + " ($" + String.format("%.2f", price) + ")";
    }
}

// 2. Customer Class
class Customer {
    private int id;
    private String name;
    private String email;

    public Customer(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
}

// 3. Cart Class (Uses ArrayList)
class Cart {
    private ArrayList<Product> items;
    private double discountPercentage;

    public Cart() {
        this.items = new ArrayList<>();
        this.discountPercentage = 0.0;
    }

    // Add product to cart
    public void addProduct(Product product) {
        items.add(product);
        System.out.println("Added: " + product.getName());
    }

    // Remove product by ID
    public void removeProduct(int productId) {
        boolean removed = items.removeIf(p -> p.getId() == productId);
        if (removed) {
            System.out.println("Removed product ID: " + productId);
        } else {
            System.out.println("Product ID " + productId + " not found in cart.");
        }
    }

    // Apply percentage discount
    public void applyDiscount(double percentage) {
        if (percentage >= 0 && percentage <= 100) {
            this.discountPercentage = percentage;
            System.out.println("Applied " + percentage + "% discount.");
        } else {
            System.out.println("Invalid discount percentage.");
        }
    }

    // Calculate raw subtotal
    public double calculateSubtotal() {
        double total = 0;
        for (Product p : items) {
            total += p.getPrice();
        }
        return total;
    }

    // Calculate final total after discount
    public double calculateTotalPrice() {
        double subtotal = calculateSubtotal();
        double discountAmount = subtotal * (discountPercentage / 100.0);
        return subtotal - discountAmount;
    }

    public ArrayList<Product> getItems() {
        return new ArrayList<>(items); // Return a copy for safety
    }

    public double getDiscountPercentage() {
        return discountPercentage;
    }

    public void clearCart() {
        items.clear();
        discountPercentage = 0.0;
    }
}

// 4. Order Class
class Order {
    private static int orderCounter = 1000;
    private int orderId;
    private Customer customer;
    private ArrayList<Product> orderedItems;
    private double finalAmount;

    public Order(Customer customer, Cart cart) {
        this.orderId = ++orderCounter;
        this.customer = customer;
        this.orderedItems = cart.getItems();
        this.finalAmount = cart.calculateTotalPrice();
    }

    // Generate and print order receipt
    public void generateOrderSummary() {
        System.out.println("\n================ ORDER RECEIPT ================");
        System.out.println("Order ID   : #" + orderId);
        System.out.println("Customer   : " + customer.getName() + " (" + customer.getEmail() + ")");
        System.out.println("-----------------------------------------------");
        System.out.println("Items Purchased:");
        for (Product p : orderedItems) {
            System.out.println("  * " + p);
        }
        System.out.println("-----------------------------------------------");
        System.out.printf("Final Total Paid: $%.2f%n", finalAmount);
        System.out.println("===============================================\n");
    }
}

// 5. Main Class to Run & Test
public class OnlineShoppingSystem {
    public static void main(String[] args) {
        // Create Products
        Product p1 = new Product(101, "Wireless Mouse", 25.00);
        Product p2 = new Product(102, "Mechanical Keyboard", 85.00);
        Product p3 = new Product(103, "USB-C Hub", 40.00);

        // Create Customer
        Customer customer = new Customer(1, "Aarav Sharma", "aarav@example.com");

        // Create Cart and Perform Operations
        Cart cart = new Cart();
        cart.addProduct(p1);
        cart.addProduct(p2);
        cart.addProduct(p3);

        // Remove a product
        cart.removeProduct(103); // Removes USB-C Hub

        // Check total before discount
        System.out.printf("Subtotal: $%.2f%n", cart.calculateSubtotal());

        // Apply a 10% discount
        cart.applyDiscount(10.0);
        System.out.printf("Total after discount: $%.2f%n", cart.calculateTotalPrice());

        // Generate Order
        if (!cart.getItems().isEmpty()) {
            Order order = new Order(customer, cart);
            order.generateOrderSummary();
            cart.clearCart(); // Empty cart after checkout
        } else {
            System.out.println("Cannot generate order: Cart is empty.");
        }
    }
}
