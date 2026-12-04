package utility;

public class Person {
	
	private String name;
	private Date bdate;
	
	
	public Person() {
		
	}


	public Person(String name, int d ,int m,int y ) {
		this.name = name;
		this.bdate = new Date(d,m,y);
	}
	
	public void display() {
		System.out.println("Name :"+name);
		System.out.print("Birth Date :");
		bdate.display();
		
	}
	public String getName() {
		return name;
	}
	

}
