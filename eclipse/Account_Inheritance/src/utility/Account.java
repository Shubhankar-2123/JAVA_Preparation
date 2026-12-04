package utility;

public class Account {
	private int accno;
	private String name;
	protected double balance;
	
	
	public Account() {}
	
	public Account(int accno, String name, double balance) {
		this.accno = accno;
		this.name = name;
		this.balance = balance;
	}
	public void withDraw(double amt) {}

	public double calBalance() {
		return balance;
	}
}
