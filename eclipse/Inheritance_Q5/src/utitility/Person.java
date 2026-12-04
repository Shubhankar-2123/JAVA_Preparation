package utitility;

import java.io.Serializable;

public class Person implements Serializable{
	
	private String name;
	protected Date bdate;
	
	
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
