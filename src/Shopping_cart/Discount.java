package Shopping_cart;

public interface Discount {

    double applyDiscount(double amount);

    String getCouponCode();
}