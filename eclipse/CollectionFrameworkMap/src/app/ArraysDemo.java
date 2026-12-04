package app;

import java.util.Arrays;



public class ArraysDemo {

	public static void main(String[] args) {
		Integer [] arr = {23,4,5,6343,573,43,7,5};
		Integer [] arr1 = arr.clone();
//		Arrays arr1 = new Arrays();
		
		System.out.println("Implement toString(): "+Arrays.toString(arr));
		
		Arrays.fill(arr, 0);
		
		System.out.println("Implement fill(): "+Arrays.toString(arr));
		
		Arrays.fill(arr, 0,4,20);
		System.out.println("Implement fill(arr,0,4,20) with range: "+Arrays.toString(arr));

		
		
		Integer [] arr2 = arr.clone();
		System.out.println("Implement clone(): "+Arrays.toString(arr2));
		
		System.out.println("Implement equlas(): "+Arrays.equals(arr, arr2));
		
		Arrays.sort(arr1,0,4);
		System.out.println("Implement sort(): "+Arrays.toString(arr1));
	}

}
