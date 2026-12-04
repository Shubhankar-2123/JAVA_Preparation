package utility;

import java.util.Objects;

public class Student {
	private int s_id;
	private String name;
	private String city;
	private float percentage;
	
	public Student() {
	}

	public Student(int s_id, String name, String city, float percentage) {
		this.s_id = s_id;
		this.name = name;
		this.city = city;
		this.percentage = percentage;
	}

	@Override
	public String toString() {
		return "Student [s_id=" + s_id + ", name=" + name + ", city=" + city + ", percentage=" + percentage + "]";
	}

	@Override
	public int hashCode() {
		int code;
		if(percentage >90) {
			code = 1;
		}else if(percentage >70 && percentage <= 90) {
			code = 2;
		}else if(percentage >50 && percentage <= 70) {
			code = 3;
		}else {
			code = 4;
		}
		return code;
	}

	@Override
	public boolean equals(Object obj) {
		boolean flag = false;
		if(obj instanceof Student) {
			Student std = (Student)obj;
			if(this.s_id == std.s_id && this.name.equals(std.name) && this.city.equals(std.city) && this.percentage == std.percentage){
				
				flag = true;
			}
		}
		return flag;
	}
	
	
}
