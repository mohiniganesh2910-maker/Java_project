package Demo;

class SavingAccount extends BankAccount {

final double MIN_BAL = 1000;

   SavingAccount(double balance) {
        super(balance);
    }

    @Override
    
    void withdraw(double amount) {

        if (balance - amount >= MIN_BAL) {
            balance = balance - amount;
            System.out.println("Amount withdrawn: " + amount);
        } else {
            System.out.println("Withdrawal not allowed!");
            System.out.println("Minimum balance of " + MIN_BAL
                    + " must be maintained.");
        }
    }
}

