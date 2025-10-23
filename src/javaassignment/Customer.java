package javaassignment;

	import java.util.ArrayList;
	import java.util.List;

	public class Customer {
	    private int customerId;
	    private String name;
	    private String phone;
	    private List<Order> orders;

	    public Customer(int customerId, String name, String phone) {
	        this.customerId = customerId;
	        this.name = name;
	        this.phone = phone;
	        this.orders = new ArrayList<>();
	    }

	    public int getCustomerId() { return customerId; }
	    public String getName() { return name; }
	    public String getPhone() { return phone; }
	    public List<Order> getOrders() { return orders; }

	    public void addOrder(Order o) { orders.add(o); }

	    public void displayOrders() {
	        System.out.println("Orders for customer: " + name + " (ID: " + customerId + ")");
	        if (orders.isEmpty()) System.out.println("  No orders placed yet.");
	        else for (Order o : orders) {
	            o.displayInvoice();
	            System.out.println("-------------------------------------");
	        }
	    }
	}
