package Shopping_cart;

	public class FlatDiscount extends CouponDiscount {

	    private double discountAmount;

	    public FlatDiscount(String couponCode,
	                        double discountAmount) {

	        super(couponCode);

	        if (discountAmount <= 0) {
	            throw new IllegalArgumentException(
	                "Invalid discount amount");
	        }

	        this.discountAmount = discountAmount;
	    }

	    @Override
	    public double applyDiscount(double amount) {

	        return Math.min(discountAmount, amount);
	    }
	}

