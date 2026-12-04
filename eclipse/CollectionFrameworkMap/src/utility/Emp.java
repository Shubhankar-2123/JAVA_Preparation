package utility;

public class Emp implements Comparable<Emp> {
	private int e_id;
	private String name;
	public float salary;
	private String dept;
	
	
	public Emp() {
	}




	public Emp(int e_id, String name, float salary, String dept) {
		this.e_id = e_id;
		this.name = name;
		this.salary = salary;
		this.dept = dept;
	}




	

	public int getE_id() {
		return e_id;
	}




	public void setE_id(int e_id) {
		this.e_id = e_id;
	}




	public String getName() {
		return name;
	}




	public void setName(String name) {
		this.name = name;
	}




	public String getDept() {
		return dept;
	}




	public void setDept(String dept) {
		this.dept = dept;
	}




	@Override
	public String toString() {
		return "Emp [e_id=" + e_id + ", name=" + name + ", salary=" + salary + ", dept=" + dept + "]";
	}




	@Override
	public int compareTo(Emp o) {
		int diff = 0;
		diff =this.dept.compareTo( o.dept);
		if(diff == 0) {
			diff = Float.compare( o.salary,this.salary);
			if(diff == 0) {
				diff = this.name.compareTo(o.name);
				if(diff ==0) {
					diff = 	this.e_id - o.e_id;
				}
			}
		}
		return diff;
	}
	
	
}
