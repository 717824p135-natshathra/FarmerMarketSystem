package javaassignment;

	public class Delivery {
	    private int deliveryId;
	    private Order order;
	    private String address;
	    private String status;

	    public Delivery(int deliveryId, Order order, String address) {
	        this.deliveryId = deliveryId;
	        this.order = order;
	        this.address = address;
	        this.status = "Scheduled";
	    }

	    public int getDeliveryId() { return deliveryId; }
	    public String getAddress() { return address; }
	    public String getStatus() { return status; }

	    public void schedule() {
	        if (!order.isPaymentSettled()) {
	            System.out.println("Cannot schedule delivery: Payment not settled for order " + order.getOrderId());
	            return;
	        }
	        status = "Scheduled";
	        System.out.printf("Delivery #%d scheduled to %s for Order #%d%n", deliveryId, address, order.getOrderId());
	    }

	    public void markDelivered() {
	        status = "Delivered";
	        order.setStatus("Delivered");
	        System.out.printf("Delivery #%d marked Delivered for Order #%d%n", deliveryId, order.getOrderId());
	    }

	    public void displayDelivery() {
	        System.out.printf("Delivery ID:%d | Order ID:%d | Address:%s | Status:%s%n",
	                deliveryId, order.getOrderId(), address, status);
	    }
	}

