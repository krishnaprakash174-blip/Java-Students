import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

// 1. Abstract Base Class
abstract class Product {
    private String productId;
    private String name;
    private double price;

    public Product(String productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    // Abstract method for polymorphism (each subclass defines its own discount logic)
    public abstract double calculateDiscount();

    // Concrete method relying on polymorphic calculateDiscount()
    public double getFinalPrice() {
        return price - calculateDiscount();
    }

    // Getters
    public String getProductId() { return productId; }
    public String getName() { return name; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return String.format("[%s] %-18s | Base: $%7.2f | Discount: $%6.2f | Final: $%7.2f",
                productId, name, price, calculateDiscount(), getFinalPrice());
    }
}

// 2. Child Class: Electronics
class Electronics extends Product {
    private int warrantyMonths;

    public Electronics(String productId, String name, double price, int warrantyMonths) {
        super(productId, name, price);
        this.warrantyMonths = warrantyMonths;
    }

    // Polymorphic discount: 10% flat discount, plus an extra 5% if price > $500
    @Override
    public double calculateDiscount() {
        double discountRate = (getPrice() > 500.0) ? 0.15 : 0.10;
        return getPrice() * discountRate;
    }

    public int getWarrantyMonths() { return warrantyMonths; }
}

// 3. Child Class: Clothing
class Clothing extends Product {
    private String size;
    private boolean isSeasonalClearance;

    public Clothing(String productId, String name, double price, String size, boolean isSeasonalClearance) {
        super(productId, name, price);
        this.size = size;
        this.isSeasonalClearance = isSeasonalClearance;
    }

    // Polymorphic discount: 30% off on clearance items, otherwise 15% off
    @Override
    public double calculateDiscount() {
        double discountRate = isSeasonalClearance ? 0.30 : 0.15;
        return getPrice() * discountRate;
    }

    public String getSize() { return size; }
}

// 4. Child Class: Grocery
class Grocery extends Product {
    private int daysUntilExpiry;

    public Grocery(String productId, String name, double price, int daysUntilExpiry) {
        super(productId, name, price);
        this.daysUntilExpiry = daysUntilExpiry;
    }

    // Polymorphic discount: 50% off if expiring within 3 days, otherwise 5% off
    @Override
    public double calculateDiscount() {
        double discountRate = (daysUntilExpiry <= 3) ? 0.50 : 0.05;
        return getPrice() * discountRate;
    }

    public int getDaysUntilExpiry() { return daysUntilExpiry; }
}

// 5. Main Application Class
public class ECommerceApp {
    public static void main(String[] args) {
        // Store products in an ArrayList using the abstract parent type
        List<Product> inventory = new ArrayList<>();

        inventory.add(new Electronics("E101", "4K Smart TV", 800.00, 24));
        inventory.add(new Electronics("E102", "Wireless Mouse", 40.00, 12));
        inventory.add(new Clothing("C201", "Winter Jacket", 120.00, "L", true));
        inventory.add(new Clothing("C202", "Cotton T-Shirt", 25.00, "M", false));
        inventory.add(new Grocery("G301", "Organic Milk", 5.00, 2));
        inventory.add(new Grocery("G302", "Olive Oil", 18.00, 180));

        System.out.println("=== ORIGINAL INVENTORY (Polymorphic Discounts Applied) ===");
        printProducts(inventory);

        // Sort using Comparator: By Final Price (Ascending)
        Comparator<Product> byFinalPriceAsc = new Comparator<Product>() {
            @Override
            public int compare(Product p1, Product p2) {
                return Double.compare(p1.getFinalPrice(), p2.getFinalPrice());
            }
        };
        Collections.sort(inventory, byFinalPriceAsc);
        System.out.println("\n=== SORTED BY FINAL PRICE (Low to High) ===");
        printProducts(inventory);

        // Sort using Comparator (Lambda expression): By Discount Amount (Descending)
        inventory.sort((p1, p2) -> Double.compare(p2.calculateDiscount(), p1.calculateDiscount()));
        System.out.println("\n=== SORTED BY DISCOUNT AMOUNT (High to Low) ===");
        printProducts(inventory);

        // Sort using Comparator.comparing: Alphabetically by Product Name
        inventory.sort(Comparator.comparing(Product::getName));
        System.out.println("\n=== SORTED BY PRODUCT NAME (A-Z) ===");
        printProducts(inventory);
    }

    private static void printProducts(List<Product> products) {
        for (Product p : products) {
            System.out.println(p);
        }
    }
}
