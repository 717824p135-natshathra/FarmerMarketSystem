package javaassignment;

	public class ReturnRequest {
	    private int returnId;
	    private Order order;
	    private OrderItem item;
	    private int quantity;
	    private String status;
	    private String reason;

	    public ReturnRequest(int returnId, Order order, OrderItem item, int quantity, String reason) {
	        this.returnId = returnId;
	        this.order = order;
	        this.item = item;
	        this.quantity = quantity;
	        this.reason = reason;
	        this.status = "Pending";
	    }

	    public int getReturnId() { return returnId; }
	    public String getStatus() { return status; }

	    public boolean processReturn() {
	        if (quantity <= 0) {
	            status = "Rejected";
	            System.out.println("Return rejected: invalid quantity.");
	            return false;
	        }
	        if (quantity > item.getQuantity()) {
	            status = "Rejected";
	            System.out.println("Return rejected: cannot return more than purchased quantity.");
	            return false;
	        }
	        item.getProduct().increaseStock(quantity);
	        status = "Approved";
	        double refund = item.getProduct().getPrice() * quantity;
	        order.decreaseTotalAmount(refund);
	        System.out.printf("Return #%d approved. Product %s restocked by %d units. Refund: %.2f%n",
	                returnId, item.getProduct().getName(), quantity, refund);
	        return true;
	    }

	    public void displayReturn() {
	        System.out.printf("Return ID:%d | Order ID:%d | Product:%s | Qty:%d | Status:%s | Reason:%s%n",
	                returnId, order.getOrderId(), item.getProduct().getName(), quantity, status, reason);
	    }
	}


