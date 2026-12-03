import java.util.ArrayList;
import java.util.List;

// Parent class
abstract class Vehicle {
    private String vehicleId;
    private String brand;
    protected double baseRatePerDay;

    public Vehicle(String vehicleId, String brand, double baseRatePerDay) {
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.baseRatePerDay = baseRatePerDay;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public String getBrand() {
        return brand;
    }

    // Method to be overridden by child classes
    public abstract double calculateRentalCharge(int days);

    public void displayDetails(int days) {
        System.out.printf("ID: %s | Brand: %-10s | Type: %-6s | Days: %d | Total Charge: ₹%.2f%n",
                vehicleId, brand, this.getClass().getSimpleName(), days, calculateRentalCharge(days));
    }
}

// Child class 1: Car
class Car extends Vehicle {
    private boolean hasAirConditioning;

    public Car(String vehicleId, String brand, double baseRatePerDay, boolean hasAirConditioning) {
        super(vehicleId, brand, baseRatePerDay);
        this.hasAirConditioning = hasAirConditioning;
    }

    @Override
    public double calculateRentalCharge(int days) {
        double acCharge = hasAirConditioning ? 300.0 * days : 0.0;
        return (baseRatePerDay * days) + acCharge;
    }
}

// Child class 2: Bike
class Bike extends Vehicle {
    private boolean helmetIncluded;

    public Bike(String vehicleId, String brand, double baseRatePerDay, boolean helmetIncluded) {
        super(vehicleId, brand, baseRatePerDay);
        this.helmetIncluded = helmetIncluded;
    }

    @Override
    public double calculateRentalCharge(int days) {
        double helmetFee = helmetIncluded ? 50.0 : 0.0;
        // 10% discount if rented for more than 5 days
        double total = (baseRatePerDay * days) + helmetFee;
        if (days > 5) {
            total *= 0.90;
        }
        return total;
    }
}

// Child class 3: Truck
class Truck extends Vehicle {
    private double loadCapacityInTons;

    public Truck(String vehicleId, String brand, double baseRatePerDay, double loadCapacityInTons) {
        super(vehicleId, brand, baseRatePerDay);
        this.loadCapacityInTons = loadCapacityInTons;
    }

    @Override
    public double calculateRentalCharge(int days) {
        // Additional ₹500 per ton per day
        double heavyLoadFee = loadCapacityInTons * 500.0 * days;
        return (baseRatePerDay * days) + heavyLoadFee;
    }
}

// Main class to test the system
public class VehicleRentalSystem {
    public static void main(String[] args) {
        // Using ArrayList to store parent class references
        List<Vehicle> rentedVehicles = new ArrayList<>();

        // Adding different child objects to the ArrayList
        rentedVehicles.add(new Car("C101", "Maruti", 1500.0, true));
        rentedVehicles.add(new Bike("B202", "Royal Enfield", 600.0, true));
        rentedVehicles.add(new Truck("T303", "Tata", 3000.0, 2.5));

        int rentalDays = 4;

        System.out.println("--- Vehicle Rental Summary ---");
        // Runtime polymorphism: JVM calls the overridden method of the actual object type
        for (Vehicle v : rentedVehicles) {
            v.displayDetails(rentalDays);
        }
    }
}
