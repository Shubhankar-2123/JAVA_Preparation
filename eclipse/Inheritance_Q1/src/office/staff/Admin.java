package office.staff;

public class Admin extends Employee {
	private double allowance;
	
	public Admin() {
		// TODO Auto-generated constructor stub
	}

	

	public Admin(String name, int d, int m, int y, int id, double salary, double allowance) {
		super(name, d, m, y, id, salary);
		this.allowance = allowance;
	}



	@Override
	public double calSalary() {
		// TODO Auto-generated method stub
		return super.calSalary() + allowance;
	}



	@Override
	public void display() {
		// TODO Auto-generated method stub
		super.display();
		System.out.println("Allowance : "+allowance);
	}
	public double getAllowance() {
		return allowance;
	}

}
