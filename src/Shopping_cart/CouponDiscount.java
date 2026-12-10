package Shopping_cart;

public abstract class CouponDiscount implements  Discount {
	protected String couponCode;

    public CouponDiscount(String couponCode) {
        this.couponCode = couponCode;
    }

    public String getCouponCode() {
        return couponCode;
    }

    public abstract double applyDiscount(double amount);
}

