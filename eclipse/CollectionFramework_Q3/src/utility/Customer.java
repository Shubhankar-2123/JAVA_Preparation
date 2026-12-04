package utility;

public class Customer {
	private String name;
	private String email;
	private long contactno;
	
	
	public Customer() {
	}


	public Customer(String name, String email, long contactno) {
		this.name = name;
		this.email = email;
		this.contactno = contactno;
	}


	@Override
	public String toString() {
		return "Customer [name=" + name + ", email=" + email + ", contactno=" + contactno + "]";
	}
	
	
	
}
