public class BankAccountDemo{
	public static void main(String []args){
		BankAccount b1 = new BankAccount(101,30000);
		b1.display();
		BankAccount.updateInterestRate(9);
		b1.display();
	}
}
