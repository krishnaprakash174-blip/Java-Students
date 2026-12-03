import java.util.*;

// 1. Customer Class
class Customer {
    private String customerId;
    private String name;
    private String address;

    public Customer(String customerId, String name, String address) {
        this.customerId = customerId;
        this.name = name;
        this.address = address;
    }

    public String getName() { return name; }
    public String getAddress() { return address; }

    @Override
    public String toString() {
        return name + " (" + address + ")";
    }
}

// 2. DeliveryPerson Class
class DeliveryPerson {
    private String personId;
    private String name;
    private boolean isAvailable;

    public DeliveryPerson(String personId, String name) {
        this.personId = personId;
        this.name = name;
        this.isAvailable = true;
    }

    public String getName() { return name; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }

    @Override
    public String toString() {
        return name + " [ID: " + personId + "]";
    }
}

// 3. Order Class (Implements Comparable for PriorityQueue)
class Order implements Comparable<Order> {
    private String orderId;
    private Customer customer;
    private String itemDetails;
    private int priority; // 1 = High (Urgent), 2 = Medium, 3 = Low
    private String status;
    private DeliveryPerson assignedPerson;

    public Order(String orderId, Customer customer, String itemDetails, int priority) {
        this.orderId = orderId;
        this.customer = customer;
        this.itemDetails = itemDetails;
        this.priority = priority;
        this.status = "PENDING";
    }

    public String getOrderId() { return orderId; }
    public int getPriority() { return priority; }
    public DeliveryPerson getAssignedPerson() { return assignedPerson; }

    public void assignDeliveryPerson(DeliveryPerson person) {
        this.assignedPerson = person;
        this.status = "OUT_FOR_DELIVERY";
        person.setAvailable(false);
    }

    public void completeOrder() {
        this.status = "COMPLETED";
        if (this.assignedPerson != null) {
            this.assignedPerson.setAvailable(true);
        }
    }

    // Lower number = Higher priority in PriorityQueue
    @Override
    public int compareTo(Order other) {
        return Integer.compare(this.priority, other.priority);
    }

    @Override
    public String toString() {
        String driver = (assignedPerson != null) ? assignedPerson.getName() : "Unassigned";
        return String.format("Order[%s | Item: %s | Priority: %d | Customer: %s | Driver: %s | Status: %s]",
                orderId, itemDetails, priority, customer.getName(), driver, status);
    }
}

// 4. Delivery Management System
class DeliveryManagementSystem {
    // Queue for incoming/standard pending orders (FIFO)
    private Queue<Order> pendingOrdersQueue;
    
    // PriorityQueue to process orders based on priority
    private PriorityQueue<Order> priorityProcessingQueue;
    
    // Queue to manage available delivery personnel
    private Queue<DeliveryPerson> availableDrivers;
    
    // List to track active and completed orders
    private List<Order> activeOrders;
    private List<Order> completedOrders;

    public DeliveryManagementSystem() {
        this.pendingOrdersQueue = new LinkedList<>();
        this.priorityProcessingQueue = new PriorityQueue<>();
        this.availableDrivers = new LinkedList<>();
        this.activeOrders = new ArrayList<>();
        this.completedOrders = new ArrayList<>();
    }

    // Register a new delivery person
    public void addDeliveryPerson(DeliveryPerson person) {
        availableDrivers.offer(person);
        System.out.println("Registered Driver: " + person);
    }

    // Place a new order into the pending queue
    public void placeOrder(Order order) {
        pendingOrdersQueue.offer(order);
        System.out.println("Order Added to Pending Queue: " + order.getOrderId() + " (Priority " + order.getPriority() + ")");
    }

    // Move pending orders into the PriorityQueue for prioritized dispatch
    public void schedulePendingOrders() {
        while (!pendingOrdersQueue.isEmpty()) {
            priorityProcessingQueue.offer(pendingOrdersQueue.poll());
        }
        System.out.println("\n--- All pending orders moved to Priority Processing Queue ---");
    }

    // Assign available delivery persons to highest-priority orders
    public void processNextOrder() {
        if (priorityProcessingQueue.isEmpty()) {
            System.out.println("No orders waiting in the priority queue.");
            return;
        }
        if (availableDrivers.isEmpty()) {
            System.out.println("No delivery drivers currently available for Order: " + priorityProcessingQueue.peek().getOrderId());
            return;
        }

        Order highestPriorityOrder = priorityProcessingQueue.poll();
        DeliveryPerson driver = availableDrivers.poll();

        highestPriorityOrder.assignDeliveryPerson(driver);
        activeOrders.add(highestPriorityOrder);

        System.out.println("Dispatched -> " + highestPriorityOrder);
    }

    // Mark an active order as delivered and free up the driver
    public void markOrderDelivered(String orderId) {
        Iterator<Order> iterator = activeOrders.iterator();
        while (iterator.hasNext()) {
            Order order = iterator.next();
            if (order.getOrderId().equals(orderId)) {
                order.completeOrder();
                iterator.remove();
                completedOrders.add(order);
                
                // Return driver to the available pool
                availableDrivers.offer(order.getAssignedPerson());
                System.out.println("Delivered -> " + order);
                return;
            }
        }
        System.out.println("Active order ID " + orderId + " not found.");
    }

    // Display system status
    public void printSummary() {
        System.out.println("\n================ SYSTEM SUMMARY ================");
        System.out.println("Pending Orders (Unscheduled): " + pendingOrdersQueue.size());
        System.out.println("Queued for Dispatch (Priority): " + priorityProcessingQueue.size());
        System.out.println("Out for Delivery: " + activeOrders.size());
        System.out.println("Completed Orders: " + completedOrders.size());
        for (Order o : completedOrders) {
            System.out.println("  ✔ " + o);
        }
        System.out.println("Available Drivers: " + availableDrivers.size());
        System.out.println("================================================\n");
    }
}

// 5. Main Execution Class
public class DeliveryManagement {
    public static void main(String[] args) {
        DeliveryManagementSystem dms = new DeliveryManagementSystem();

        // 1. Add Delivery Personnel
        dms.addDeliveryPerson(new DeliveryPerson("D1", "Arjun"));
        dms.addDeliveryPerson(new DeliveryPerson("D2", "Meera"));

        // 2. Create Customers
        Customer c1 = new Customer("C101", "Ravi", "12 Anna Salai");
        Customer c2 = new Customer("C102", "Priya", "45 Marina Beach Rd");
        Customer c3 = new Customer("C103", "Karthik", "88 T Nagar");

        System.out.println();

        // 3. Place Orders (Priority: 1 = High, 2 = Medium, 3 = Low)
        dms.placeOrder(new Order("ORD-01", c1, "Books", 3));            // Low priority
        dms.placeOrder(new Order("ORD-02", c2, "Emergency Medicine", 1)); // High priority
        dms.placeOrder(new Order("ORD-03", c3, "Groceries", 2));        // Medium priority

        // 4. Move pending orders to PriorityQueue
        dms.schedulePendingOrders();

        // 5. Process orders (ORD-02 and ORD-03 will be dispatched first due to priority)
        dms.processNextOrder(); // Dispatches ORD-02 (Priority 1) to Arjun
        dms.processNextOrder(); // Dispatches ORD-03 (Priority 2) to Meera
        dms.processNextOrder(); // Fails gracefully: No drivers available for ORD-01

        // 6. Complete an order to free up a driver
        System.out.println();
        dms.markOrderDelivered("ORD-02"); // Frees up Arjun

        // 7. Process remaining order now that Arjun is available
        dms.processNextOrder(); // Dispatches ORD-01 (Priority 3) to Arjun
        dms.markOrderDelivered("ORD-03");
        dms.markOrderDelivered("ORD-01");

        // 8. Final Report
        dms.printSummary();
    }
}
