package app;

import java.util.Scanner;

public class Array {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the Size of an array : ");
		int size = sc.nextInt();
		int [] arr = new int[size];
		System.out.println("Enter "+size+" elements :");
		for(int i = 0 ; i < size ; i++) {
			System.out.print("Element "+i+" : ");
			arr[i] = sc.nextInt();
			System.out.println();
		}
		
		System.out.print("Enter the Index : ");
		int index = sc.nextInt();
		try {
			System.out.println("The Element at "+index+" is : "+arr[index]);
		}
		catch (Exception e){
			e.printStackTrace();
		}

	}

}
