package utitility;

import java.time.LocalDate;
import java.time.Period;

public class Student extends Person {
	private int id;
	private float percentage;
	private Course course;
	private String PRN;
	private transient int age;
	public Student() {
	}
	
	
	 

	 public Student(int id, String name,float percentage, Course course, String pRN, int d, int m, int y) {
		super(name, d, m, y);
		this.id = id;
		this.percentage = percentage;
		this.course = course;
		PRN = pRN;
        this.age = calculateAge(d, m, y);
	}


	 private int calculateAge(int d, int m, int y) {
	        LocalDate dob = LocalDate.of(y, m, d);
	        LocalDate today = LocalDate.now();
	        return Period.between(dob, today).getYears();
	    }

	 public String toString() {
		 
		 
		 	
	     return "Student [ID=" + id  + ", Percentage=" + percentage +", Course= "+course+", PRN= "+PRN+", Age= "+age+ "%]";
	   }
	
	
	public double getPercentage() {
		return percentage;
	}
	
}


















//reate a student class it will have data members as stuid int name string percent float 2 constructor 
//.tostring menthod getter setter as per requirement
