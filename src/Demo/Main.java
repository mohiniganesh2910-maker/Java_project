package Demo;

public class Main {

  public static void main(String[] args) {

   SavingAccount acc = new SavingAccount(5000);
		
  acc.displayBalance();
  acc.deposit(2000);
  acc.displayBalance();
		
  acc.withdraw(5000);
  acc.displayBalance();
		
  acc.withdraw(1500);
  acc.displayBalance();
}
}