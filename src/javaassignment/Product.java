package javaassignment;

public class Product {

    private int productId;
    private String name;
    private double price;
    private int stock;
    private Vendor vendor;

    public Product(int productId, String name, double price, int stock) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public int getProductId() { return productId; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }
    public Vendor getVendor() { return vendor; }
    public void setVendor(Vendor v) { this.vendor = v; }

    public boolean reduceStock(int qty) {
        if (qty <= 0) return false;
        if (stock >= qty) {
            stock -= qty;
            return true;
        }
        return false;
    }

    public void increaseStock(int qty) {
        if (qty > 0) stock += qty;
    }

    public void displayInfo() {
        System.out.printf("  Product ID:%d | %s | Price: %.2f | Stock: %d | Vendor: %s%n",
                productId, name, price, stock, vendor != null ? vendor.getName() : "N/A");
    }
}

