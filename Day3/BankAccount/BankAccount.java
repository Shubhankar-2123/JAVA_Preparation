public class BankAccount{
	private int accno;
	private float balance;
	
	private static float int_rate;

	static {
		int_rate = 7.25f;
	}
	public BankAccount(){
		accno = 0;
		balance = 0;
	}
	public BankAccount(int a, float b){
		accno = a;
		balance = b;
	}
	public void display(){
		System.out.println("Balance : "+(balance+balance*(int_rate/100))+"  -> at rate : "+int_rate);
		
	}
	public static void updateInterestRate(float newRateOfInterest){
		int_rate = newRateOfInterest;
		
	}

	
}