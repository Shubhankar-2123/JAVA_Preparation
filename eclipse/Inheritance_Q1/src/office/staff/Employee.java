package office.staff;


import utility.Person;

public class Employee extends Person{
	
	private int id;
	private double salary;
	public Employee() {
	}

	
	public Employee(String name, int d, int m, int y, int id, double salary) {
		super(name, d, m, y);
		this.id = id;
		this.salary = salary;
	}


	public void display() {
		
		super.display();
		System.out.println("Id :"+id);
		System.out.println("Salary :"+salary);

	}
	public double calSalary() {
		return salary;
	}
	

}
