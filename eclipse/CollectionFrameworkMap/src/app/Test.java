package app;

import utility.ArrayOperations;
import utility.MyClass;

public class Test {

	public static void main(String[] args) {
//		
//		MyClass<Integer> obj = new MyClass<>(23);
//		
//		System.out.println(obj.getValue());
//		
		Integer [] arr = {23,53,6,68,87,4};
//		ArrayOperations.PrintArray(arr);
		ArrayOperations.searchInArray(arr, 68);
		ArrayOperations.sort(arr);
		String [] str= {"tom","Som","gauh","mom"};
//		ArrayOperations.PrintArray(str);
		ArrayOperations.searchInArray(str, "tom");
		ArrayOperations.sort(str);
	}

}
