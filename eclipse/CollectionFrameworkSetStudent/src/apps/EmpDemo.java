package apps;

import java.util.Set;
import java.util.TreeSet;

import utility.Emp;

public class EmpDemo {

	public static void main(String[] args) {
		
		
		Set<Emp> set = new TreeSet<Emp>();
		
		set.add(new Emp(101,"Tom",70000.00f,"AC"));
		set.add(new Emp(102,"kom",80000.00f,"BDA"));
		set.add(new Emp(103,"Rom",90000.00f,"AC"));
		set.add(new Emp(101,"Som",70000.00f,"AC"));
		set.add(new Emp(104,"Tom",70000.00f,"AC"));
		
		for(Emp e: set) {
			System.out.println(e);
		}

	}

}
