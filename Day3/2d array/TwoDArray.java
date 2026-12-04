import java.util.*;
public class TwoDArray{
	public static void main(String [] args){
		int total = 0;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the no. of rows : ");
		int rows = sc.nextInt();
		System.out.print("Enter the no. of columns : ");
		int cols = sc.nextInt();
		int [][] arr = new int[rows][cols];

		for(int i = 0; i < arr.length; i++){
			for(int j = 0 ; j<arr[i].length; j++){
				System.out.print("Enter the element : ");
				arr[i][j] = sc.nextInt();
			}
		}
		System.out.println("Addition of elements in rows:- ");
		for(int i = 0; i < arr.length; i++){
			int sum = 0;
			for(int j = 0 ; j<arr[i].length; j++){
				
				sum += arr[i][j];
			}
		
			System.out.println("Sum of "+i+" row is : "+sum);

		}
		System.out.println("Addition of elements in columns:- ");
		for(int i = 0; i < arr.length; i++){
			int sum = 0;
			for(int j = 0 ; j<arr[i].length; j++){
				
				sum += arr[j][i];
				total += arr[j][i];
			}
			System.out.println("Sum of "+i+" row is : "+sum);

		}
		System.out.println("Sum of all elements is: "+total);
	}
}