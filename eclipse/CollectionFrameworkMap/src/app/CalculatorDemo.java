package app;

import utility.Calculator;

public class CalculatorDemo {

	public static void main(String[] args) {
		
		Calculator<Integer> obj = new Calculator<>(3,4);
		
		System.out.println(obj.add());
		
		Calculator<Double> obj1 = new Calculator<>(3.5,4.6);
		
		
		System.out.println(obj1.add());
	}
}
