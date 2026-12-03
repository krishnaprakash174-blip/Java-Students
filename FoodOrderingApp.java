import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

// 1. Food Class
class Food {
    private int id;
    private String name;
    private double price;

    public Food(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return id + ". " + name + " - Rs. " + String.format("%.2f", price);
    }
}

// 2. Restaurant Class (Uses ArrayList for Menu)
class Restaurant {
    private String name;
    private ArrayList<Food> menu;

    public Restaurant(String name) {
        this.name = name;
        this.menu = new ArrayList<>();
    }

    public String getName() { return name; }

    public void addFoodToMenu(Food food) {
        menu.add(food);
    }

    public void displayMenu() {
        System.out.println("\n--- " + name + " Menu ---");
        for (Food food : menu) {
            System.out.println(food);
        }
    }

    public Food getFoodById(int id) {
        for (Food food : menu) {
            if (food.getId() == id) {
                return food;
            }
        }
        return null;
    }
}

// 3. Customer Class (Uses ArrayList for Cart)
class Customer {
    private String name;
    private String address;
    private ArrayList<Food> cart;

    public Customer(String name, String address) {
        this.name = name;
        this.address = address;
        this.cart = new ArrayList<>();
    }

    public String getName() { return name; }
    public String getAddress() { return address; }
    public ArrayList<Food> getCart() { return cart; }

    public void addToCart(Food food) {
        if (food != null) {
            cart.add(food);
            System.out.println("Added to cart: " + food.getName());
        } else {
            System.out.println("Invalid Food ID!");
        }
    }

    public void clearCart() {
        cart.clear();
    }
}

// 4. Order Class
class Order {
    private static int idCounter = 1001;
    private int orderId;
    private Customer customer;
    private ArrayList<Food> items;
    private double subtotal;
    private double discount;
    private double finalAmount;
    private String status;

    public Order(Customer customer, String promoCode) {
        this.orderId = idCounter++;
        this.customer = customer;
        this.items = new ArrayList<>(customer.getCart());
        this.status = "Order Placed (Preparing)";
        calculateBill(promoCode);
    }

    // Calculate bill & Apply offers
    private void calculateBill(String promoCode) {
        subtotal = 0;
        for (Food item : items) {
            subtotal += item.getPrice();
        }

        discount = 0;
        if (promoCode.equalsIgnoreCase("SAVE10") && subtotal >= 300) {
            discount = subtotal * 0.10; // 10% off on orders >= 300
        } else if (promoCode.equalsIgnoreCase("FLAT50") && subtotal >= 200) {
            discount = 50.0; // Flat Rs. 50 off on orders >= 200
        }

        double taxableAmount = subtotal - discount;
        double gst = taxableAmount * 0.05; // 5% GST
        finalAmount = taxableAmount + gst;
    }

    public int getOrderId() { return orderId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public void printReceipt() {
        System.out.println("\n================ RECEIPT ================");
        System.out.println("Order ID : #" + orderId);
        System.out.println("Customer : " + customer.getName());
        System.out.println("Address  : " + customer.getAddress());
        System.out.println("-----------------------------------------");
        for (Food item : items) {
            System.out.printf("%-25s Rs. %.2f%n", item.getName(), item.getPrice());
        }
        System.out.println("-----------------------------------------");
        System.out.printf("Subtotal                 : Rs. %.2f%n", subtotal);
        System.out.printf("Offer Discount           : -Rs. %.2f%n", discount);
        System.out.printf("GST (5%%)                 : +Rs. %.2f%n", (subtotal - discount) * 0.05);
        System.out.printf("TOTAL PAYABLE            : Rs. %.2f%n", finalAmount);
        System.out.println("Status                   : " + status);
        System.out.println("=========================================\n");
    }

    @Override
    public String toString() {
        return "Order #" + orderId + " | Customer: " + customer.getName() +
               " | Total: Rs. " + String.format("%.2f", finalAmount) +
               " | Status: " + status;
    }
}

// 5. Main Application (Uses Queue for Order Tracking)
public class FoodOrderingApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Setup Restaurant & Menu
        Restaurant restaurant = new Restaurant("Spice Garden");
        restaurant.addFoodToMenu(new Food(1, "Masala Dosa", 120.00));
        restaurant.addFoodToMenu(new Food(2, "Paneer Butter Masala", 240.00));
        restaurant.addFoodToMenu(new Food(3, "Chicken Biryani", 280.00));
        restaurant.addFoodToMenu(new Food(4, "Garlic Naan", 50.00));
        restaurant.addFoodToMenu(new Food(5, "Filter Coffee", 40.00));

        // Queue to manage live orders in FIFO order
        Queue<Order> orderQueue = new LinkedList<>();

        System.out.println("Welcome to " + restaurant.getName() + "!");
        System.out.print("Enter Customer Name: ");
        String custName = scanner.nextLine();
        System.out.print("Enter Delivery Address: ");
        String custAddress = scanner.nextLine();
        Customer customer = new Customer(custName, custAddress);

        boolean running = true;
        while (running) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Display Menu & Add Food to Cart");
            System.out.println("2. View Cart & Checkout (Apply Offer & Calculate Bill)");
            System.out.println("3. Track Live Orders (Queue)");
            System.out.println("4. Kitchen: Dispatch Next Order (Dequeue)");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    restaurant.displayMenu();
                    System.out.print("Enter Food ID to add to cart (0 to go back): ");
                    int foodId = scanner.nextInt();
                    if (foodId != 0) {
                        Food selected = restaurant.getFoodById(foodId);
                        customer.addToCart(selected);
                    }
                    break;

                case 2:
                    if (customer.getCart().isEmpty()) {
                        System.out.println("Your cart is empty! Add items first.");
                    } else {
                        System.out.println("\nAvailable Offers:");
                        System.out.println("- SAVE10 : 10% off on orders above Rs. 300");
                        System.out.println("- FLAT50 : Flat Rs. 50 off on orders above Rs. 200");
                        System.out.print("Enter Promo Code (or press Enter to skip): ");
                        String promo = scanner.nextLine().trim();

                        Order newOrder = new Order(customer, promo);
                        orderQueue.add(newOrder); // Add order to Queue
                        newOrder.printReceipt();
                        customer.clearCart();
                    }
                    break;

                case 3:
                    System.out.println("\n--- LIVE ORDER TRACKING QUEUE ---");
                    if (orderQueue.isEmpty()) {
                        System.out.println("No active orders in the queue.");
                    } else {
                        int position = 1;
                        for (Order order : orderQueue) {
                            System.out.println(position + ". " + order);
                            position++;
                        }
                    }
                    break;

                case 4:
                    if (orderQueue.isEmpty()) {
                        System.out.println("No pending orders to dispatch.");
                    } else {
                        Order completedOrder = orderQueue.poll(); // Remove oldest order (FIFO)
                        completedOrder.setStatus("Out for Delivery / Delivered");
                        System.out.println("Dispatched: " + completedOrder);
                    }
                    break;

                case 5:
                    running = false;
                    System.out.println("Thank you for ordering!");
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
        scanner.close();
    }
}
