package apps;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

import utility.Emp;

public class EmpDemoCompator {

	public static void main(String[] args) {
		
		Set<Emp> set = new TreeSet<Emp>((s1,s2)-> { int diff = Float.compare(s1.salary, s2.salary);  return diff;});
		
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
