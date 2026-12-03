import java.util.ArrayDeque;
import java.util.Queue;

class Customer {
    private final int id;
    private final String name;
    private final int ticketsRequested;

    public Customer(int id, String name, int ticketsRequested) {
        this.id = id;
        this.name = name;
        this.ticketsRequested = ticketsRequested;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getTicketsRequested() { return ticketsRequested; }

    @Override
    public String toString() {
        return "Customer #" + id + " (" + name + " - " + ticketsRequested + " tickets)";
    }
}

public class BookingQueue {
    private final Queue<Customer> bookingQueue;
    private int availableTickets;

    public BookingQueue(int totalTickets) {
        this.bookingQueue = new ArrayDeque<>();
        this.availableTickets = totalTickets;
    }

    public void joinQueue(Customer customer) {
        bookingQueue.offer(customer);
        System.out.println("Joined queue: " + customer);
    }

    public void processNextCustomer() {
        if (bookingQueue.isEmpty()) {
            System.out.println("Queue is empty. No customers to process.");
            return;
        }
    
    Customer current = bookingQueue.poll();
        int requested = current.getTicketsRequested();

        if (availableTickets >= requested) {
            availableTickets -= requested;
            System.out.println("SUCCESS: Booked " + requested + " ticket(s) for " + current.getName() + 
                               ". Remaining tickets: " + availableTickets);
        } else if (availableTickets > 0) {
            System.out.println("PARTIAL/FAILED: " + current.getName() + " requested " + requested + 
                               ", but only " + availableTickets + " left.");
        } else {
            System.out.println("SOLD OUT: Could not book for " + current.getName() + ".");
        }
    }

    public void processsAll() {
        System.out.println("Processing all customers in the queue...");
        while (!bookingQueue.isEmpty()) {
            processNextCustomer();
        }
        System.out.println("All customers processed. Remaining tickets: " + availableTickets);
    }

    public int getQueueSize() {
        return bookingQueue.size();
    }
}

public class BookingQueueDemo {
    public static void main(String[] args) {
        BookingQueue bookingQueue = new BookingQueue(5); // Total tickets available

        // Customers joining the queue
        bookingQueue.joinQueue(new Customer(1, "Alice", 2));
        bookingQueue.joinQueue(new Customer(2, "Bob", 3));
        bookingQueue.joinQueue(new Customer(3, "Charlie", 1));
        bookingQueue.joinQueue(new Customer(4, "Diana", 4));

        // Process all customers in the queue
        bookingQueue.processsAll();
    }
}