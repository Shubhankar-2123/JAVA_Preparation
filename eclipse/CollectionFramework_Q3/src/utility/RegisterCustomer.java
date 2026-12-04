package utility;

public class RegisterCustomer extends Customer {
	
	private int regno;

	public RegisterCustomer() {
	}

	public RegisterCustomer(String name, String email, long contactno, int regno) {
		super(name, email, contactno);
		this.regno = regno;
	}

	@Override
	public String toString() {
		return "RegisterCustomer [regno=" + regno + "]";
	}
	
	
}
