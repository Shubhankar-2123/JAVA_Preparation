package apps;

import java.util.Scanner;

import utility.CopyContent;

public class CopyDemo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Source file:");
		String source =sc.next();
		System.out.println("Enter Destination file:");

		String destination = sc.next();
		
		CopyContent c = new CopyContent(source,destination);
		Thread t = new Thread(c);
		t.start();
	}

}
