package javaassignment;

import java.util.ArrayList;
import java.util.List;

public class Vendor {
    private int vendorId;
    private String name;
    private String contact;
    private List<Product> products = new ArrayList<>();

    public Vendor(int vendorId, String name, String contact) {
        this.vendorId = vendorId;
        this.name = name;
        this.contact = contact;
    }

    public int getVendorId() {
        return vendorId;
    }

    public String getName() {
        return name;
    }

    public String getContact() {
        return contact;
    }

    public void addProduct(Product p) {
        p.setVendor(this);
        products.add(p);
    }

    public List<Product> getProducts() {
        return products;
    }

    public Product getProductById(int id) {
        for (Product p : products)
            if (p.getProductId() == id)
                return p;
        return null;
    }

    public void displayInventory() {
        System.out.println("Vendor: " + name + " (ID: " + vendorId + ")");
        if (products.isEmpty()) {
            System.out.println("  No products available.");
        } else {
            for (Product p : products)
                System.out.printf("  %d | %s | %.2f | Stock: %d%n",
                        p.getProductId(), p.getName(), p.getPrice(), p.getStock());
        }
    }
}

