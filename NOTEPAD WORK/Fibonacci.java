public class Fibonacci{
	public static void main(String [] args){
		int num = 10;
		int start = 0;
		int first = 1;
		int sum ;
		System.out.print("Fibonacci Series upto "+num+" elements :"+start +" "+ first);
		while(num > 2){
			sum = start + first;
			start = first ;
			first = sum;
			System.out.print(" "+sum);
			num--;
		}
	}
}