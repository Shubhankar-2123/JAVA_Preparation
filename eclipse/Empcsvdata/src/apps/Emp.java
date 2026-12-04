package apps;



public class Emp {
	private int id;
	private String name,dept;
	private float salary;
	private String city;
	public Emp() {
	}

	public Emp(int id, String name, String dept, float salary, String city) {
		this.id = id;
		this.name = name;
		this.dept = dept;
		this.salary = salary;
		this.city = city;
	}

	@Override
	public String toString() {
		return "Emp [id=" + id + ", name=" + name + ", dept=" + dept + ", salary=" + salary + ", city=" + city + "]";
	}

	

	
}
