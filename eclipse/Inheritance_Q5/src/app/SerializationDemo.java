package app;

import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import utitility.Course;
import utitility.Student;

public class SerializationDemo {

	public static void main(String[] args) throws Exception {
		
		Course c1 = new Course(101,"AC",100000);
		
		Student[] studentArray = new Student[3];
        studentArray[0] = new Student(101, "Alice", 85.5f,c1,"94",23,04,2005);
        studentArray[1] = new Student(102, "Bob", 92.4f,c1,"60",24,05,2004);
        studentArray[2] = new Student(103, "Charlie", 78.9f,c1,"12",24,05,2002);
        
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("Student.txt"));
        for(Student s: studentArray) {
        	oos.writeObject(s);
        }
        oos.close();
	}

}
