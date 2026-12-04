package Demo;

import java.util.*;
import java.util.Scanner;

public class MainDemo {
	public static void main(String [] args) {
		Scanner sc = new Scanner(System.in);
		List<String> list = new ArrayList<>();
		
		for(int i = 0; i < 5 ;i++) {
			System.out.println("Enter the element:");
			list.add(sc.nextLine());
			
		}
		System.out.println(list);
		System.out.println("Enter the index no. to remove element");
		int index = sc.nextInt();
		
		list.remove(index);
		System.out.println(list);
		System.out.println("-----------------------------------------------");

		int size = list.size();
		System.out.println("The Size of the ArrayList is: "+size);
		
		System.out.println("-----------------------------------------------");

		
		System.out.println("Display elements using advance for loop");
		for(String s: list) {
			System.out.println(s);
		}
		System.out.println("-----------------------------------------------");

		System.out.println("Display elements using iterator");
		
		Iterator<String> it= list.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		System.out.println("-----------------------------------------------");
		

		System.out.println("Display last to first");
		ListIterator<String> iList= list.listIterator();
		while(iList.hasNext()) {
			iList.next();
		}
		while(iList.hasPrevious()) {
			System.out.println(iList.previous());
		}
		
		System.out.println("-----------------------------------------------");

		System.out.println("Display elements using  forEach() ");
		

		list.forEach(s->System.out.println(s));
		
		System.out.println("-----------------------------------------------");
		System.out.println("Display Sorted elements");
		
		Collections.sort(list);
		System.out.println(list);
		
		System.out.println("-----------------------------------------------");

		System.out.println("Display elements in reverse order");
		Collections.reverse(list);
		System.out.println(list);

		
		System.out.println("-----------------------------------------------");
		System.out.println("Enter the String to find.");
		String line = sc.next();
		
		if(list.contains(line)) {
			System.out.println("The string is present at :"+list.indexOf(line));
		}else {
			System.out.println("Line not present.");
		}
		
		
		
	}
}
