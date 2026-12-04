package app;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class User {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str = sc.next();
		
		Set<Character> set = new HashSet<>();
		
		for(int i = 0;i<str.length();i++) {
			char ch =str.charAt(i);
			
			if(set.contains(ch)) {
				System.out.println(ch);
			}else {
			set.add(ch);
			}
		}
		
		System.out.println(set);
		
		
		sc.close();
	}

}
