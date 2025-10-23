package javaassignment;

	import java.util.ArrayList;
	import java.util.List;

	public class Order {
	    private int orderId;
	    private Customer customer;
	    private List<OrderItem> items;
	    private double totalAmount;
	    private boolean paymentSettled;
	    private Delivery delivery;
	    private String status;

	    public Order(int orderId, Customer customer) {
	        this.orderId = orderId;
	        this.customer = customer;
	        this.items = new ArrayList<>();
	        this.totalAmount = 0.0;
	        this.paymentSettled = false;
	        this.delivery = null;
	        this.status = "Created";
	    }

	    public int getOrderId() { return orderId; }
	    public Customer getCustomer() { return customer; }
	    public List<OrderItem> getItems() { return items; }
	    public double getTotalAmount() { return totalAmount; }
	    public boolean isPaymentSettled() { return paymentSettled; }
	    public void setPaymentSettled(boolean settled) { this.paymentSettled = settled; }
	    public void setStatus(String s) { this.status = s; }
	    public String getStatus() { return status; }

	    public boolean addItem(Product product, int qty) {
	        if (product == null || qty <= 0) return false;
	        if (product.getStock() < qty) {
	            System.out.println("Not enough stock for product: " + product.getName());
	            return false;
	        }
	        OrderItem oi = new OrderItem(product, qty);
	        items.add(oi);
	        calculateTotal();
	        return true;
	    }

	    public void calculateTotal() {
	        totalAmount = 0;
	        for (OrderItem oi : items) {
	            oi.calculateLineTotal();
	            totalAmount += oi.getLineTotal();
	        }
	    }

	    public boolean confirmOrder() {
	        if (items.isEmpty()) {
	            System.out.println("Cannot confirm empty order.");
	            return false;
	        }
	        for (OrderItem oi : items) {
	            if (oi.getProduct().getStock() < oi.getQuantity()) {
	                System.out.println("Insufficient stock for product: " + oi.getProduct().getName());
	                return false;
	            }
	        }
	        for (OrderItem oi : items) oi.getProduct().reduceStock(oi.getQuantity());
	        status = "Confirmed";
	        System.out.printf("Order #%d confirmed. Total: %.2f%n", orderId, totalAmount);
	        return true;
	    }

	    public void assignDelivery(Delivery d) {
	        this.delivery = d;
	        this.status = "Scheduled for Delivery";
	    }

	    public void displayInvoice() {
	        System.out.println("Order ID: " + orderId + " | Customer: " + customer.getName() + " | Status: " + status);
	        if (items.isEmpty()) System.out.println("  No items.");
	        else for (OrderItem oi : items) oi.displayItem();
	        System.out.printf("  Total Amount: %.2f | Payment Settled: %s%n", totalAmount, paymentSettled ? "Yes" : "No");
	        if (delivery != null) delivery.displayDelivery();
	    }

	    public void decreaseTotalAmount(double amount) {
	        this.totalAmount -= amount;
	        if (this.totalAmount < 0) this.totalAmount = 0;
	    }
	}

