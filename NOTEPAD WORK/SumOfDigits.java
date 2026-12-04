public class SumOfDigits{
	public static void main(String [] args){
		int num = 12345;
		int sum = 0;
		
		
		while(num != 0){
			sum = sum + num%10;
			num = num/10;
			if(sum > 9 && num == 0 ){
				num = sum;
				sum = 0;
				
			}
                  


			
		}
		System.out.print("Sum of the number upto single digit is "+sum);
		
	}
}