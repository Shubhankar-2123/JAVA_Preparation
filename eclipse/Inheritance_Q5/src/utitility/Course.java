package utitility;

import java.io.Serializable;

public class Course implements Serializable {
	private int id;
	private String c_name;
	private double fees;
//	private Student [] arr;

	public Course() {
	}
	public Course(int id, String c_name, double fees) {
		this.id = id;
		this.c_name = c_name;
		this.fees = fees;
	}
	@Override
	public String toString() {
		return "Course [id=" + id + ", c_name=" + c_name + ", fees=" + fees + "]";
	}
	


	
//	public Student getTopper() {
//        // Handle empty array case safely
//        if (arr == null || arr.length == 0) {
//            return null;
//        }
//
//      
//        Student topper = arr[0];
//
//        for (int i = 1; i < arr.length; i++) {
//            if (arr[i].getPercentage() > topper.getPercentage()) {
//                topper = arr[i]; 
//            }
//        }
//        return topper;
//    }
}














//class course ,id int , name string, arr of students 2 constructor ,
//get topper , public student gettopper() ,main -> arr of 5 stduent and create a obj of course by passing this arr of student and call gettooper and it will return student