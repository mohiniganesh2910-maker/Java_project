package Shopping_cart;

public class OrderItem {


	    private String productName;
	    private double price;
	    private int quantity;

	    public OrderItem(CartItem item) {

	        this.productName = item.getProduct().getName();
	        this.price = item.getProduct().getPrice();
	        this.quantity = item.getQuantity();
	    }

	    public double getTotal() {
	        return price * quantity;
	    }

	    public void displayOrderItem() {

	        System.out.println(
	            productName + " | Quantity: " + quantity +
	            " | Total: Rs." + getTotal());
	    }
	}

