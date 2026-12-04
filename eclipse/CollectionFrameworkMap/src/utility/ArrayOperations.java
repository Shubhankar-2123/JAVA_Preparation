package utility;

import java.util.Arrays;

public class ArrayOperations {

	public static<T> void PrintArray(T [] arr) {
		for(T n : arr) {
			System.out.println(n);
		}
	}
	
	public static <T>void  searchInArray(T []arr,T key ){
		boolean flag = false;
		int i ;
		for( i = 0; i < arr.length;i++) {
			if(arr[i].equals(key)) {
				flag = true;
				break;
			}
			
		}
		if(flag) {
			System.out.println("The "+key+" is present at index "+i);
		}
		else {
			System.out.println(key+" Not Found in an array");
		}
	}
	
	public static <T extends Comparable<? super T>> void sort(T[] arr) {

		Arrays.sort(arr);
		for(T n : arr) {
			System.out.println(n);
		}        
    }
}
