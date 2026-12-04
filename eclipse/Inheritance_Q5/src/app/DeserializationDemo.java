package app;

import java.io.FileInputStream;
import java.io.ObjectInputStream;

import utitility.Student;

public class DeserializationDemo {

	public static void main(String[] args)throws Exception {
		ObjectInputStream ois = new ObjectInputStream(new FileInputStream("Student.txt"));
		
		Student [] sarr = new Student[3];
		for(int i = 0 ; i < sarr.length ;i++) {
			Object obj = ois.readObject();
			if(obj instanceof Student) {
				sarr[i] = (Student)obj;
				System.out.println(sarr[i]);
			}
		}
		
		
		ois.close();
		
	}

}
