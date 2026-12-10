package Shopping_cart;

public class CashPayement implements Payment {

    @Override
    public boolean pay(double amount) {

        System.out.println("Cash on Delivery Selected.");

        System.out.println(
            "Amount to be paid: Rs." + amount);

        return true;
    }
}
