package apps;

import java.util.HashSet;
import java.util.Set;

import utility.Student;

public class StudentDemo {

	public static void main(String[] args) {

		Set<Student> set = new HashSet<Student>();
		set.add(new Student(101,"tom","Pune",99));
		set.add(new Student(102,"tom","Pune",80));
		set.add(new Student(103,"tom","Pune",75));
		set.add(new Student(104,"tom","Pune",70));
		set.add(new Student(105,"tom","Pune",60));
		set.add(new Student(106,"tom","Pune",50));
		set.add(new Student(107,"tom","Pune",90));
		set.add(new Student(108,"tom","Pune",90));
		set.add(new Student(109,"tom","Pune",30));
		set.add(new Student(110,"tom","Pune",20));
		
		for(Student s: set) {
			System.out.println(s);
		}

	}

}
