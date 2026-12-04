public class Prime{
	public static void main(String [] args){
		int num = 9;
		Boolean flag  = true;
		for(int i = 2 ; i * i <= num ;i++){
			if(num % i == 0){
				flag = false;
				break;
			}
		}
		if(flag){
			System.out.println(num +" is a Prime number.");
		}else{
			System.out.println(num +" is not prime number.");
		}

	}
}