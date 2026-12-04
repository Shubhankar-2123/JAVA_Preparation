import java.util.*;
public class Array{
	public static void main(String [] args){
		int minIndex = 0;
		int maxIndex = 0;

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Size of array: ");
		int size = sc.nextInt();
		
		int [] arr = new int[size];
		System.out.println("Enter "+size+" Numbers : " );
		for(int i = 0 ; i < size ;i++){
			System.out.println("Number "+i);
			arr[i] = sc.nextInt();
		}

		for(int i = 0; i < size ;i++){
			if(arr[i] < arr[minIndex]){
				minIndex = i;
			}
			if(arr[i] > arr[maxIndex]){
				maxIndex = i;
			}
		}

		System.out.println("Smallest number is : "+arr[minIndex]);
		System.out.println("Largest number is : "+arr[maxIndex]);
	}
}