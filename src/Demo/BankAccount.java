package Demo;

public class BankAccount {
	
	    protected double balance;

	    BankAccount(double balance) {
	        this.balance = balance;
	    }

	    void deposit(double amount) {
	        balance = balance + amount;
	        System.out.println("Amount deposited: " + amount);
	    }

	    void withdraw(double amount) {
	        if (amount <= balance) {
	            balance = balance - amount;
	            System.out.println("Amount withdrawn: " + amount);
	        } else {
	            System.out.println("Cannot withdraw Insufficient balance");
	        }
	    }

	    void displayBalance() {
	        System.out.println("Balance: " + balance);
	    }
	}

