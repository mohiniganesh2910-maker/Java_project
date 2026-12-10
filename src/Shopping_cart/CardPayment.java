package Shopping_cart;

public class CardPayment implements Payment{
	@Override
    public boolean pay(double amount) {

        System.out.println("Processing Card Payment...");

        System.out.println(
            "Card Payment Successful: Rs." + amount);

        return true;
    }
}

