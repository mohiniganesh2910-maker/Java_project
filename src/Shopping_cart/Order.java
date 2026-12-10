 package Shopping_cart;


	import java.util.ArrayList;

	public class Order {

	    private int orderId;
	    private Customer customer;
	    private ArrayList<OrderItem> orderItems;

	    private double subtotal;
	    private double discount;
	    private double tax;
	    private double total;

	    private OrderStatus status;
	    private PaymentMethod paymentMethod;

	    private Cart cart;

	    public Order(int orderId, Customer customer,
	                 Cart cart, Discount discountCoupon) {

	        if (cart == null || cart.isEmpty()) {
	            throw new IllegalArgumentException(
	                "Shopping cart is empty");
	        }

	        this.orderId = orderId;
	        this.customer = customer;
	        this.cart = cart;

	        orderItems = new ArrayList<OrderItem>();

	        for (CartItem item : cart.getItems()) {

	            orderItems.add(new OrderItem(item));
	        }

	        status = OrderStatus.PENDING;
	        paymentMethod = null;

	        calculateTotal(discountCoupon);
	    }

	    // Calculate subtotal, discount, tax and final amount
	    public void calculateTotal(Discount discountCoupon) {

	        subtotal = 0;

	        for (OrderItem item : orderItems) {
	            subtotal = subtotal + item.getTotal();
	        }

	        discount = 0;

	        if (discountCoupon != null) {
	            discount = discountCoupon.applyDiscount(subtotal);
	        }

	        discount = Math.max(0, Math.min(discount, subtotal));

	        double taxableAmount = subtotal - discount;

	        // Tax rate is 18% 
	        tax = taxableAmount * 18 / 100;

	        total = taxableAmount + tax;
	    }

	    // Process payment
	    public boolean processPayment(Payment payment,
	                                  PaymentMethod method) {

	        if (payment == null || method == null) {
	            throw new IllegalArgumentException(
	                "Invalid payment method");
	        }

	        boolean result = payment.pay(total);

	        if (result) {
	            status = OrderStatus.SUCCESS;
	            paymentMethod = method;
	            cart.clearCart();
	        } else {
	            status = OrderStatus.FAILED;
	        }

	        return result;
	    }

	    // Generate order summary
	    public void generateSummary() {

	        System.out.println("\n========== ORDER SUMMARY ==========");

	        System.out.println("Order ID: " + orderId);

	        System.out.println(
	            "Customer: " + customer.getName());

	        System.out.println("\nPurchased Items:");

	        for (OrderItem item : orderItems) {
	            item.displayOrderItem();
	        }

	        System.out.println("-----------------------------------");

	        System.out.println("Subtotal: Rs." + subtotal);
	        System.out.println("Discount: Rs." + discount);
	        System.out.println("Tax: Rs." + tax);
	        System.out.println("Final Amount: Rs." + total);

	        System.out.println("Payment Method: " + paymentMethod);
	        System.out.println("Order Status: " + status);

	        System.out.println("===================================");
	    }

	    public double getTotal() {
	        return total;
	    }

	    public OrderStatus getStatus() {
	        return status;
	    }
	}

