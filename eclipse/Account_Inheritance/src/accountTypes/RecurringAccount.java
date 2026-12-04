package accountTypes;

import utility.Account;

public class RecurringAccount extends Account {

	private float installment_amt ;
	private int noOfInstallments ;
	private static float intrestRate;
	
	static {
		intrestRate = 5;
	}
	public RecurringAccount() {
		// TODO Auto-generated constructor stub
	}
	public RecurringAccount(int accno, String name, double balance, float installment_amt, int noOfInstallments) {
		super(accno, name, balance);
		this.installment_amt = installment_amt;
		this.noOfInstallments = noOfInstallments;
	}
	@Override
	public void withDraw(double amt) {
        System.out.println("Transaction Denied: Withdrawals are NOT permitted from a Recurring Account.");
    }
	@Override
	public double calBalance() {
		// TODO Auto-generated method stub
		return super.calBalance() + (installment_amt * noOfInstallments) + (intrestRate/100);
	}
	
	

	
	

}
