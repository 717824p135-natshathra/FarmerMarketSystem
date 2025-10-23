package javaassignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FarmersMarketSystem {

    private static Scanner sc = new Scanner(System.in);
    private static List<Vendor> vendors = new ArrayList<>();
    private static List<Customer> customers = new ArrayList<>();
    private static List<Order> orders = new ArrayList<>();
    private static int vendorCounter = 1;
    private static int productCounter = 1;
    private static int customerCounter = 1;
    private static int orderCounter = 1;
    private static int paymentCounter = 1;
    private static int deliveryCounter = 1;
    private static int returnCounter = 1;

    public static void main(String[] args) {
        while (true) {
            printMenu();
            int choice = readInt("Enter choice: ");
            switch (choice) {
                case 1 -> addVendor();
                case 2 -> addProductToVendor();
                case 3 -> addCustomer();
                case 4 -> placeOrder();
                case 5 -> recordPayment();
                case 6 -> scheduleDelivery();
                case 7 -> requestReturn();
                case 8 -> displayInventory();
                case 9 -> displayCustomerOrders();
                case 10 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
            System.out.println();
        }
    }

    private static void printMenu() {
        System.out.println("=== FARMERS' MARKET MENU ===");
        System.out.println("1. Add Vendor");
        System.out.println("2. Add Product to Vendor");
        System.out.println("3. Add Customer");
        System.out.println("4. Place Order");
        System.out.println("5. Record Payment");
        System.out.println("6. Schedule Delivery");
        System.out.println("7. Request Return");
        System.out.println("8. Display Vendor-wise Inventory");
        System.out.println("9. Display Customer Orders");
        System.out.println("10. Exit");
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String s = sc.nextLine();
                return Integer.parseInt(s.trim());
            } catch (Exception e) {
                System.out.println("Invalid integer. Try again.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String s = sc.nextLine();
                return Double.parseDouble(s.trim());
            } catch (Exception e) {
                System.out.println("Invalid number. Try again.");
            }
        }
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    private static void addVendor() {
        String name = readLine("Enter vendor name: ");
        String contact = readLine("Enter vendor contact: ");
        Vendor v = new Vendor(vendorCounter++, name, contact);
        vendors.add(v);
        System.out.println("Vendor added with ID: " + v.getVendorId());
    }

    private static Vendor findVendorById(int id) {
        for (Vendor v : vendors) {
            if (v.getVendorId() == id)
                return v;
        }
        return null;
    }

    private static void addProductToVendor() {
        if (vendors.isEmpty()) {
            System.out.println("No vendors available. Add a vendor first.");
            return;
        }

        displayAllVendors();
        int vid = readInt("Enter vendor ID to add product to: ");
        Vendor v = findVendorById(vid);
        if (v == null) {
            System.out.println("Vendor not found.");
            return;
        }

        String pname = readLine("Enter product name: ");
        double price = readDouble("Enter product price: ");
        int stock = readInt("Enter initial stock quantity: ");
        Product p = new Product(productCounter++, pname, price, stock);
        v.addProduct(p);
        System.out.println("Product added under vendor " + v.getName() + " with Product ID: " + p.getProductId());
    }

    private static void displayAllVendors() {
        System.out.println("Vendors:");
        for (Vendor v : vendors)
            System.out.printf("  ID:%d | Name:%s | Contact:%s%n", v.getVendorId(), v.getName(), v.getContact());
    }

    private static void addCustomer() {
        String name = readLine("Customer name: ");
        String phone = readLine("Phone number: ");
        Customer c = new Customer(customerCounter++, name, phone);
        customers.add(c);
        System.out.println("Customer added with ID: " + c.getCustomerId());
    }

    private static Customer findCustomerById(int id) {
        for (Customer c : customers) {
            if (c.getCustomerId() == id)
                return c;
        }
        return null;
    }

    private static void placeOrder() {
        if (customers.isEmpty() || vendors.isEmpty()) {
            System.out.println("Need at least one customer and vendor to place order.");
            return;
        }

        displayAllCustomers();
        int cid = readInt("Enter customer ID placing the order: ");
        Customer cust = findCustomerById(cid);
        if (cust == null) {
            System.out.println("Customer not found.");
            return;
        }

        Order o = new Order(orderCounter++, cust);

        while (true) {
            displayInventorySimple();
            int pid = readInt("Enter Product ID to add to order (0 to finish): ");
            if (pid == 0) break;
            Product chosen = findProductById(pid);
            if (chosen == null) {
                System.out.println("Product not found.");
                continue;
            }
            int qty = readInt("Enter quantity: ");
            if (qty <= 0) {
                System.out.println("Quantity must be positive.");
                continue;
            }
            if (chosen.getStock() < qty) {
                System.out.println("Not enough stock. Available: " + chosen.getStock());
                continue;
            }
            boolean added = o.addItem(chosen, qty);
            if (added) System.out.println("Added to order.");
        }

        if (o.getItems().isEmpty()) {
            System.out.println("No items in order. Aborting.");
            return;
        }

        boolean confirmed = o.confirmOrder();
        if (!confirmed) {
            System.out.println("Order confirmation failed.");
            return;
        }

        orders.add(o);
        cust.addOrder(o);
        System.out.println("Order placed successfully. Order ID: " + o.getOrderId());
        o.displayInvoice();
    }

    private static void displayAllCustomers() {
        System.out.println("Customers:");
        for (Customer c : customers)
            System.out.printf("  ID:%d | %s | %s%n", c.getCustomerId(), c.getName(), c.getPhone());
    }

    private static Product findProductById(int pid) {
        for (Vendor v : vendors) {
            Product p = v.getProductById(pid);
            if (p != null) return p;
        }
        return null;
    }

    private static void recordPayment() {
        if (orders.isEmpty()) {
            System.out.println("No orders available.");
            return;
        }
        displayAllOrders();
        int oid = readInt("Enter order ID to record payment for: ");
        Order o = findOrderById(oid);
        if (o == null) {
            System.out.println("Order not found.");
            return;
        }
        if (o.isPaymentSettled()) {
            System.out.println("Payment already settled.");
            return;
        }
        Payment p = new Payment(paymentCounter++, o);
        boolean done = p.processPayment();
        if (done) System.out.println("Payment recorded. You can now schedule delivery.");
    }

    private static void displayAllOrders() {
        System.out.println("Orders:");
        for (Order o : orders)
            System.out.printf("  ID:%d | Customer:%s | Total:%.2f | Status:%s | Paid:%s%n",
                    o.getOrderId(), o.getCustomer().getName(), o.getTotalAmount(), o.getStatus(),
                    o.isPaymentSettled() ? "Yes" : "No");
    }

    private static Order findOrderById(int oid) {
        for (Order o : orders) if (o.getOrderId() == oid) return o;
        return null;
    }

    private static void scheduleDelivery() {
        if (orders.isEmpty()) {
            System.out.println("No orders available.");
            return;
        }
        displayAllOrders();
        int oid = readInt("Enter order ID to schedule delivery for: ");
        Order o = findOrderById(oid);
        if (o == null) {
            System.out.println("Order not found.");
            return;
        }
        if (!o.isPaymentSettled()) {
            System.out.println("Cannot schedule delivery. Payment not settled.");
            return;
        }
        String address = readLine("Enter delivery address: ");
        Delivery d = new Delivery(deliveryCounter++, o, address);
        d.schedule();
        o.assignDelivery(d);
    }

    private static void requestReturn() {
        if (orders.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }
        displayAllOrders();
        int oid = readInt("Enter order ID to request return for: ");
        Order o = findOrderById(oid);
        if (o == null) {
            System.out.println("Order not found.");
            return;
        }
        o.displayInvoice();
        int pid = readInt("Enter product ID from that order to return: ");
        OrderItem chosenItem = null;
        for (OrderItem oi : o.getItems()) {
            if (oi.getProduct().getProductId() == pid) {
                chosenItem = oi;
                break;
            }
        }
        if (chosenItem == null) {
            System.out.println("Product not part of that order.");
            return;
        }
        int qty = readInt("Enter quantity to return: ");
        String reason = readLine("Reason for return: ");
        ReturnRequest rr = new ReturnRequest(returnCounter++, o, chosenItem, qty, reason);
        boolean ok = rr.processReturn();
        if (ok) System.out.println("Return processed.");
        rr.displayReturn();
    }

    private static void displayInventory() {
        if (vendors.isEmpty()) {
            System.out.println("No vendors available.");
            return;
        }
        System.out.println("Vendor-wise inventory:");
        for (Vendor v : vendors) {
            v.displayInventory();
            System.out.println();
        }
    }

    private static void displayInventorySimple() {
        System.out.println("All Products (ProductID | Name | Price | Stock | Vendor):");
        for (Vendor v : vendors)
            for (Product p : v.getProducts())
                System.out.printf("  %d | %s | %.2f | %d | %s%n",
                        p.getProductId(), p.getName(), p.getPrice(), p.getStock(), v.getName());
    }

    private static void displayCustomerOrders() {
        if (customers.isEmpty()) {
            System.out.println("No customers available.");
            return;
        }
        displayAllCustomers();
        int cid = readInt("Enter customer ID to view orders: ");
        Customer c = findCustomerById(cid);
        if (c == null) {
            System.out.println("Customer not found.");
            return;
        }
        c.displayOrders();
    }
}
