package app;

import account.BankAccount;

public class Test {

	public static void main(String[] args) {
		try {
		
			BankAccount a1 = new BankAccount(101,"Shubhankar",5000);
			a1.deposit(3000);
			a1.displayBalance();
			a1.withDraw(10000);
			a1.displayBalance();
		}
		catch(IllegalArgumentException e) {e.printStackTrace();}
		catch(ArithmeticException e) {e.printStackTrace();}
		catch(Exception e) {e.printStackTrace();}
		
	}

}
