import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

// 1. Customer Class
class Customer {
    private int customerId;
    private String name;
    private String phone;

    public Customer(int customerId, String name, String phone) {
        this.customerId = customerId;
        this.name = name;
        this.phone = phone;
    }

    public int getCustomerId() { return customerId; }
    public String getName() { return name; }

    @Override
    public String toString() {
        return name + " (ID: " + customerId + ")";
    }
}

// 2. Table Class
class Table {
    private int tableId;
    private int capacity;

    public Table(int tableId, int capacity) {
        this.tableId = tableId;
        this.capacity = capacity;
    }

    public int getTableId() { return tableId; }
    public int getCapacity() { return capacity; }

    @Override
    public String toString() {
        return "Table " + tableId + " [Seats: " + capacity + "]";
    }
}

// 3. Reservation Class (Configured for HashSet Uniqueness)
class Reservation {
    private String reservationId;
    private Customer customer;
    private Table table;
    private String timeSlot;

    public Reservation(String reservationId, Customer customer, Table table, String timeSlot) {
        this.reservationId = reservationId;
        this.customer = customer;
        this.table = table;
        this.timeSlot = timeSlot;
    }

    public String getReservationId() { return reservationId; }
    public Table getTable() { return table; }
    public String getTimeSlot() { return timeSlot; }

    // Two reservations are considered duplicates if they book the SAME table at the SAME timeSlot
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Reservation that = (Reservation) o;
        return table.getTableId() == that.table.getTableId() &&
               Objects.equals(timeSlot, that.timeSlot);
    }

    @Override
    public int hashCode() {
        return Objects.hash(table.getTableId(), timeSlot);
    }

    @Override
    public String toString() {
        return "Reservation[" + reservationId + "] -> " + table + " | Time: " + timeSlot + " | Guest: " + customer;
    }
}

// 4. Booking Service
class BookingSystem {
    private List<Table> tables = new ArrayList<>();
    private Set<Reservation> reservations = new HashSet<>(); // Prevents duplicate bookings

    public void addTable(Table table) {
        tables.add(table);
    }

    // Book a table
    public boolean bookTable(String reservationId, Customer customer, int tableId, String timeSlot) {
        Table targetTable = findTableById(tableId);
        if (targetTable == null) {
            System.out.println("Failed: Table " + tableId + " does not exist.");
            return false;
        }

        Reservation newReservation = new Reservation(reservationId, customer, targetTable, timeSlot);

        // HashSet.add() returns false if an equal object already exists in the set
        if (reservations.add(newReservation)) {
            System.out.println("Success: Booked " + newReservation);
            return true;
        } else {
            System.out.println("Duplicate Blocked: Table " + tableId + " is already booked for " + timeSlot + ".");
            return false;
        }
    }

    // Cancel a reservation by ID
    public boolean cancelReservation(String reservationId) {
        boolean removed = reservations.removeIf(r -> r.getReservationId().equalsIgnoreCase(reservationId));
        if (removed) {
            System.out.println("Cancelled: Reservation " + reservationId + " has been removed.");
        } else {
            System.out.println("Failed: Reservation ID " + reservationId + " not found.");
        }
        return removed;
    }

    // Display available tables for a specific time slot
    public void displayAvailableTables(String timeSlot) {
        System.out.println("\n--- Available Tables for " + timeSlot + " ---");
        boolean anyAvailable = false;

        for (Table table : tables) {
            boolean isBooked = false;
            for (Reservation res : reservations) {
                if (res.getTable().getTableId() == table.getTableId() && res.getTimeSlot().equals(timeSlot)) {
                    isBooked = true;
                    break;
                }
            }
            if (!isBooked) {
                System.out.println(table);
                anyAvailable = true;
            }
        }

        if (!anyAvailable) {
            System.out.println("No tables available for this time slot.");
        }
        System.out.println("------------------------------------\n");
    }

    private Table findTableById(int tableId) {
        for (Table t : tables) {
            if (t.getTableId() == tableId) return t;
        }
        return null;
    }
}

// 5. Main Class to Test Requirements
public class Main {
    public static void main(String[] args) {
        BookingSystem system = new BookingSystem();

        // Setup Tables
        system.addTable(new Table(1, 2));
        system.addTable(new Table(2, 4));
        system.addTable(new Table(3, 6));

        // Setup Customers
        Customer c1 = new Customer(101, "Arjun", "9876543210");
        Customer c2 = new Customer(102, "Priya", "9123456780");

        // 1. Display available tables initially
        system.displayAvailableTables("7:00 PM");

        // 2. Book tables
        system.bookTable("RES01", c1, 1, "7:00 PM");
        system.bookTable("RES02", c2, 2, "7:00 PM");

        // 3. Attempt duplicate booking (Same table + Same time slot)
        system.bookTable("RES03", c2, 1, "7:00 PM");

        // 4. Book same table at a DIFFERENT time slot (Allowed)
        system.bookTable("RES04", c2, 1, "9:00 PM");

        // 5. Display available tables after booking
        system.displayAvailableTables("7:00 PM");

        // 6. Cancel reservation and check availability again
        system.cancelReservation("RES01");
        system.displayAvailableTables("7:00 PM");
    }
}
