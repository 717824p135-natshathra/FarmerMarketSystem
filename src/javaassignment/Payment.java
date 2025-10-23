package javaassignment;


	public class Payment {
	    private int paymentId;
	    private Order order;
	    private double amount;
	    private String status;

	    public Payment(int paymentId, Order order) {
	        this.paymentId = paymentId;
	        this.order = order;
	        this.amount = order.getTotalAmount();
	        this.status = "Pending";
	    }

	    public int getPaymentId() { return paymentId; }
	    public double getAmount() { return amount; }
	    public String getStatus() { return status; }

	    public boolean processPayment() {
	        if (amount <= 0) {
	            System.out.println("Payment amount is zero or negative.");
	            return false;
	        }
	        this.status = "Completed";
	        order.setPaymentSettled(true);
	        System.out.printf("Payment #%d processed. Amount: %.2f. Status: %s%n", paymentId, amount, status);
	        return true;
	    }
	}

