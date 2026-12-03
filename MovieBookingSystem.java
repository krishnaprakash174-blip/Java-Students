import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;
import java.util.Set;

// 1. Movie Class
class Movie {
    private String movieId;
    private String title;
    private String genre;
    private int durationMinutes;

    public Movie(String movieId, String title, String genre, int durationMinutes) {
        this.movieId = movieId;
        this.title = title;
        this.genre = genre;
        this.durationMinutes = durationMinutes;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public String toString() {
        return title + " (" + genre + ", " + durationMinutes + " mins)";
    }
}

// 2. Seat Class
class Seat {
    private String seatNumber;
    private double price;

    public Seat(String seatNumber, double price) {
        this.seatNumber = seatNumber;
        this.price = price;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public double getPrice() {
        return price;
    }

    // Override equals and hashCode so HashSet properly identifies duplicate seats
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Seat seat = (Seat) o;
        return Objects.equals(seatNumber, seat.seatNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(seatNumber);
    }

    @Override
    public String toString() {
        return seatNumber + " ($" + price + ")";
    }
}

// 3. Theatre Class
class Theatre {
    private String name;
    private Movie currentMovie;
    private List<Seat> allSeats;       // ArrayList to store all seats in order
    private Set<Seat> bookedSeats;     // HashSet to track booked seats & prevent duplicates

    public Theatre(String name, Movie currentMovie, int rows, int cols) {
        this.name = name;
        this.currentMovie = currentMovie;
        this.allSeats = new ArrayList<>();
        this.bookedSeats = new HashSet<>();
        initializeSeats(rows, cols);
    }

    // Populate seats (e.g., A1, A2, B1, B2...)
    private void initializeSeats(int rows, int cols) {
        for (int i = 0; i < rows; i++) {
            char rowChar = (char) ('A' + i);
            double price = (i == 0) ? 15.0 : 10.0; // Front row premium, others standard
            for (int j = 1; j <= cols; j++) {
                allSeats.add(new Seat(rowChar + String.valueOf(j), price));
            }
        }
    }

    public String getName() {
        return name;
    }

    public Movie getCurrentMovie() {
        return currentMovie;
    }

    // Find a Seat object by its seat number string
    public Seat getSeatByNumber(String seatNumber) {
        for (Seat seat : allSeats) {
            if (seat.getSeatNumber().equalsIgnoreCase(seatNumber)) {
                return seat;
            }
        }
        return null;
    }

    // Requirement: Display available seats
    public void displayAvailableSeats() {
        System.out.println("\n--- Seat Layout for " + name + " | Movie: " + currentMovie.getTitle() + " ---");
        for (Seat seat : allSeats) {
            if (bookedSeats.contains(seat)) {
                System.out.print("[ XX ] "); // Booked
            } else {
                System.out.print("[ " + seat.getSeatNumber() + " ] "); // Available
            }
            // Line break after every 5 seats for clean formatting
            if (seat.getSeatNumber().endsWith("5")) {
                System.out.println();
            }
        }
        System.out.println("\n([XX] = Booked, [SeatNo] = Available)");
    }

    // Requirement: Book seats & Prevent duplicate seat booking
    public boolean reserveSeat(Seat seat) {
        if (seat == null) {
            return false;
        }
        // HashSet.add() returns false if the element already exists
        return bookedSeats.add(seat);
    }

    // Release seat upon cancellation
    public boolean releaseSeat(Seat seat) {
        return bookedSeats.remove(seat);
    }
}

// 4. Booking Class
class Booking {
    private static int idCounter = 1001;
    private int bookingId;
    private String customerName;
    private Theatre theatre;
    private List<Seat> seats; // ArrayList to hold seats in a single booking

    public Booking(String customerName, Theatre theatre, List<Seat> seats) {
        this.bookingId = idCounter++;
        this.customerName = customerName;
        this.theatre = theatre;
        this.seats = new ArrayList<>(seats);
    }

    public int getBookingId() {
        return bookingId;
    }

    public Theatre getTheatre() {
        return theatre;
    }

    public List<Seat> getSeats() {
        return seats;
    }

    public double getTotalAmount() {
        double total = 0;
        for (Seat s : seats) {
            total += s.getPrice();
        }
        return total;
    }

    @Override
    public String toString() {
        return "Booking ID: " + bookingId +
               " | Customer: " + customerName +
               " | Movie: " + theatre.getCurrentMovie().getTitle() +
               " | Seats: " + seats +
               " | Total: $" + getTotalAmount();
    }
}

// 5. Main System Class
public class MovieBookingSystem {
    private static List<Booking> bookings = new ArrayList<>(); // ArrayList to store all active bookings

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Setup Movie and Theatre
        Movie movie = new Movie("M101", "Interstellar", "Sci-Fi", 169);
        Theatre theatre = new Theatre("IMAX Screen 1", movie, 4, 5); // 4 rows (A-D), 5 cols (1-5)

        while (true) {
            System.out.println("\n=== MOVIE TICKET BOOKING SYSTEM ===");
            System.out.println("1. Display Available Seats");
            System.out.println("2. Book Seats");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View All Bookings");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    theatre.displayAvailableSeats();
                    break;

                case 2:
                    bookTickets(scanner, theatre);
                    break;

                case 3:
                    cancelBooking(scanner);
                    break;

                case 4:
                    viewBookings();
                    break;

                case 5:
                    System.out.println("Exiting system. Thank you!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static void bookTickets(Scanner scanner, Theatre theatre) {
        theatre.displayAvailableSeats();
        System.out.print("Enter customer name: ");
        String customerName = scanner.nextLine();

        System.out.print("Enter seat numbers to book (comma-separated, e.g., A1,A2): ");
        String[] seatInputs = scanner.nextLine().split(",");

        List<Seat> successfullyBooked = new ArrayList<>();

        for (String input : seatInputs) {
            String seatNo = input.trim().toUpperCase();
            Seat seat = theatre.getSeatByNumber(seatNo);

            if (seat == null) {
                System.out.println("Error: Seat " + seatNo + " does not exist.");
            } else if (!theatre.reserveSeat(seat)) {
                // Prevent duplicate seat booking
                System.out.println("Error: Seat " + seatNo + " is already booked! Skipping.");
            } else {
                successfullyBooked.add(seat);
            }
        }

        if (!successfullyBooked.isEmpty()) {
            Booking newBooking = new Booking(customerName, theatre, successfullyBooked);
            bookings.add(newBooking);
            System.out.println("\nBooking Successful!");
            System.out.println(newBooking);
        } else {
            System.out.println("\nNo seats were booked.");
        }
    }

    private static void cancelBooking(Scanner scanner) {
        if (bookings.isEmpty()) {
            System.out.println("No active bookings to cancel.");
            return;
        }

        System.out.print("Enter Booking ID to cancel: ");
        int id;
        try {
            id = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid Booking ID.");
            return;
        }

        Booking bookingToRemove = null;
        for (Booking b : bookings) {
            if (b.getBookingId() == id) {
                bookingToRemove = b;
                break;
            }
        }

        if (bookingToRemove != null) {
            // Free up all seats associated with this booking in the HashSet
            for (Seat s : bookingToRemove.getSeats()) {
                bookingToRemove.getTheatre().releaseSeat(s);
            }
            bookings.remove(bookingToRemove);
            System.out.println("Booking ID " + id + " has been canceled and seats are now available.");
        } else {
            System.out.println("Booking ID " + id + " not found.");
        }
    }

    private static void viewBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }
        System.out.println("\n--- Active Bookings ---");
        for (Booking b : bookings) {
            System.out.println(b);
        }
    }
}
