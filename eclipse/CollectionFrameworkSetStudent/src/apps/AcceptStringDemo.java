package apps;

import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class AcceptStringDemo {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		Set<String> set = new TreeSet<String>((s1,s2)->{
			int diff = s1.length() - s2.length();
			if(diff== 0) {
				diff = s1.compareTo(s2);
			}
			return diff;
		});
		for(int i = 0;i<5;i++) {
			set.add(sc.next());
		}
		
		
		
		for(String s: set) {
			System.out.println(s);
		}
		sc.close();
	}

}
