package account;

public class BankAccount {
	private int accNo;
	private String accHolder;
	private double balance;
	public BankAccount() {
	}
	public BankAccount(int accNo, String accHolder, double balance) {
		this.accNo = accNo;
		this.accHolder = accHolder;
		this.balance = balance;
	}
	public void deposit(double amt){
		if(amt <= 0) {
			throw new IllegalArgumentException("Invalid deposit amount.");
		}
		else {
			balance += amt;
			System.out.println("Amount deposited Successfully");
		}
	}
	
	public void withDraw(double amt) {
		if(amt <= 0) {
			throw new IllegalArgumentException("Invalid deposit amount.");
		}else if(amt > balance) {
			throw new ArithmeticException("Insufficient balance");
		}  
		else {
			balance -= amt;
			System.out.println("Amount withdrawl Successfully");
		}
		
	}
	public void displayBalance() {
		System.out.println("Your Balance is : "+balance);
	}
}
