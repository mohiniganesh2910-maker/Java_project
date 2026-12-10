package Shopping_cart;

public class PercentageDiscount extends CouponDiscount {

    private double percentage;

    public PercentageDiscount(String couponCode,
                              double percentage) {

        super(couponCode);

        if (percentage <= 0 || percentage > 100) {
            throw new IllegalArgumentException(
                "Invalid discount percentage");
        }

        this.percentage = percentage;
    }

    @Override
    public double applyDiscount(double amount) {

        return amount * percentage / 100;
    }
}