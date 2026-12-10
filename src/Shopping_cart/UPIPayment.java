package Shopping_cart;

public class UPIPayment implements Payment {
	 @Override
	    public boolean pay(double amount) {

	        System.out.println("Processing UPI Payment...");

	        System.out.println(
	            "UPI Payment Successful: Rs." + amount);

	        return true;
	    }
	}

