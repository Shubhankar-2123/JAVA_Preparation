package app;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import utility.Emp;

public class EmpDemoCompator {

	public static void main(String[] args) {
		
		List<Emp> list = new ArrayList<Emp>();
		
		list.add(new Emp(101,"Tom",70000.00f,"AC"));
		list.add(new Emp(102,"kom",80000.00f,"BDA"));
		list.add(new Emp(103,"Rom",90000.00f,"AC"));
		list.add(new Emp(101,"Som",70000.00f,"AC"));
		list.add(new Emp(104,"Tom",70000.00f,"AC"));
		
		list.sort(Comparator.comparingDouble(emp -> emp.getName()));

		for(Emp e: list) {
			System.out.println(e);
		}
	}

}
