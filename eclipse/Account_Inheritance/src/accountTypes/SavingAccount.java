package accountTypes;

import utility.Account;

public class SavingAccount extends Account {

	private static float intrestRate;
	static {
		intrestRate = 10;
	}
	
	public SavingAccount() {
		// TODO Auto-generated constructor stub
	}

	public SavingAccount(int accno, String name, double balance) {
		super(accno, name, balance);
		
	}

	@Override
	public void withDraw(double amt) {
		if(amt < balance) {
			if(balance - amt > 1000) {
				balance = balance - amt ;
				System.out.println("WithDrawl Successful!");
			}else {
				System.out.println("Minimum balance should be 1000!");
			}
		}else {
			System.out.println("Insufficient balance!");
		}
	}

	@Override
	public double calBalance() {
		// TODO Auto-generated method stub
		return super.calBalance() + (intrestRate /100);
	}
	
	

}
