public abstract class Product {
    private String id;
    private String name;
    private double basePrice;

    public Product(String id, String name, double basePrice) {
        this.id = id;
        this.name = name;
        this.basePrice = basePrice;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }

    public abstract double calPrice();

    @Override
    public String toString() {
        return String.format("ID: %s | Name: %-10s | Base Price: Rs. %10.2f | Final Price: Rs. %10.2f",
                id, name, basePrice, calPrice());
    }
}