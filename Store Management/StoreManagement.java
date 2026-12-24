import java.util.ArrayList;
import java.util.Iterator;

public class StoreManagement implements CRUD {
    private final ArrayList<Product> products = new ArrayList<>();

    public StoreManagement() {
        // Default constructor
    }

    @Override
    public boolean addProduct(Product product) {
        if (product == null || findProduct(product.getId()) != null) {
            return false;
        }
        products.add(product);
        return true;
    }

    @Override
    public Product findProduct(String id) {
        for (Product p : products) {
            if (p.getId().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }

    @Override
    public boolean updateProduct(String id, double newBasePrice) {
        Product p = findProduct(id);
        if (p != null) {
            p.setBasePrice(newBasePrice);
            return true;
        }
        return false;
    }

    @Override
    public boolean deleteProduct(String id) {
        Iterator<Product> iterator = products.iterator();
        while (iterator.hasNext()) {
            Product p = iterator.next();
            if (p.getId().equalsIgnoreCase(id)) {
                iterator.remove();
                return true;
            }
        }
        return false;
    }

    public void displayAllProducts() {
        if (products.isEmpty()) {
            System.out.println("Inventory is currently empty.");
            return;
        }
        for (Product p : products) {
            System.out.println(p.toString());
        }
    }

    public double totalInventoryValue() {
        double total = 0.0;
        for (Product p : products) {
            total += p.calPrice();
        }
        return total;
    }

    public void run() {
        System.out.println("=== 1. Adding Initial Inventory ===");
        addProduct(new ElectronicProduct("E101", "Laptop", 100000.0, 2000.0));
        addProduct(new ElectronicProduct("E102", "Mouse", 2000.0, 100.0));
        addProduct(new GroceryProduct("G201", "Rice", 3000.0, 5.0));
        addProduct(new GroceryProduct("G202", "Milk", 400.0, 5.0));
        displayAllProducts();
        System.out.println("Total Products: " + products.size() + "\n");

        System.out.println("=== 2. Finding Product G201 ===");
        Product found = findProduct("G201");
        if (found != null) {
            System.out.println("Found -> " + found);
        } else {
            System.out.println("Product G201 not found.");
        }
        System.out.println();

        System.out.println("=== 3. Updating G201 Base Price to Rs. 3,500 ===");
        if (updateProduct("G201", 3500.0)) {
            Product updated = findProduct("G201");
            System.out.printf("Updated G201 -> New Base Price: Rs. %.2f | New Calculated Price: Rs. %.2f%n%n",
                    updated.getBasePrice(), updated.calPrice());
        }

        System.out.println("=== 4. Deleting Product E102 ===");
        if (deleteProduct("E102")) {
            System.out.println("Product E102 deleted successfully.");
        }
        System.out.println("Revised Inventory:");
        displayAllProducts();
        System.out.println();

        System.out.println("=== 5. Attempting to Add Duplicate ID E101 ===");
        Product duplicate = new ElectronicProduct("E101", "Tablet", 50000.0, 1500.0);
        if (!addProduct(duplicate)) {
            System.out.println("Rejected: Product with ID E101 already exists in inventory.\n");
        }

        System.out.println("=== 6. Attempting to Delete Non-Existent ID X999 ===");
        if (!deleteProduct("X999")) {
            System.out.println("Error: Product with ID X999 not found.\n");
        }

        System.out.println("=== 7. Final Inventory Summary ===");
        System.out.println("Remaining Product Count: " + products.size());
        System.out.printf("Total Inventory Value: Rs. %.2f%n%n", totalInventoryValue());

        System.out.println("=== 8. Constructor Chaining Demonstration (E103) ===");
        ElectronicProduct e103 = new ElectronicProduct("E103", "USB Cable", 800.0);
        System.out.println("Created outside inventory -> " + e103);
        System.out.printf("E103 Calculated Price (10%% tax, Rs. 0 warranty): Rs. %.2f%n", e103.calPrice());
    }
}