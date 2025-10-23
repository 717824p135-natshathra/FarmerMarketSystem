package javaassignment;

public class OrderItem {

    private Product product;
    private Vendor vendor;
    private int quantity;
    private double lineTotal;

    public OrderItem(Product product, int quantity) {
        this.product = product;
        this.vendor = product.getVendor();
        this.quantity = quantity;
        calculateLineTotal();
    }

    public Product getProduct() { return product; }
    public Vendor getVendor() { return vendor; }
    public int getQuantity() { return quantity; }
    public double getLineTotal() { return lineTotal; }

    public void calculateLineTotal() {
        this.lineTotal = product.getPrice() * quantity;
    }

    public void displayItem() {
        String vendorName = (vendor != null) ? vendor.getName() : "Unknown Vendor";
        System.out.printf("  %s (ID:%d) x%d | Price: %.2f | LineTotal: %.2f | Vendor: %s%n",
                product.getName(), product.getProductId(), quantity, product.getPrice(), lineTotal, vendorName);
    }
}
