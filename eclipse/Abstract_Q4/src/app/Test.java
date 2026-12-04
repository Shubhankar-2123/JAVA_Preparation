package app;

import java.util.Scanner;

import myNumber.Mynumber;
import operations.AdvIntOpeartion;
import operations.BasicIntOperation;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AdvIntOpeartion op1 = new Mynumber();
		BasicIntOperation op2 = new Mynumber();
		System.out.println("Enter the number : ");
		Scanner sc = new Scanner(System.in);
		int number = sc.nextInt();
		
		System.out.println("Your number is : "+ number);
		
		if(op2.isOdd(number)) {
			System.out.println("Your number is Odd");
		}else if (op2.isEven(number)) {
			System.out.println("Your number is Even ");
		}
		if(op1.isPrime(number)) {
			System.out.println("Your number is Prime ");
		}
		op1.calFactorial(number);
		System.out.println("Factotial of number is :"+ op1.calFactorial(number));
	}

}
