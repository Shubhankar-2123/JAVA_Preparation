package app;

public class ArithmaticOperations {

	public static void main(String[] args) {
		
		try {
			int num1 = Integer.parseInt(args[0]);
			int num2 = Integer.parseInt(args[1]);
			String ch = args[2];
		
			switch(ch) {
			case "+" :{
				System.out.println(num1 + num2);
				break;
			}
			case "-" :{
				System.out.println(num1 - num2);
				break;
			}
			case "*" :{
				System.out.println(num1 * num2);
				break;
			}
			case "/" :{
				System.out.println(num1 / num2);
				break;
			}
			default : {
				System.out.println("Please Enter correct choice: ");
			}
				
			}
		
		System.out.println();
		}
		catch(ArrayIndexOutOfBoundsException | NumberFormatException | ArithmeticException e) {
			e.printStackTrace();
		}
		
		

	}

}
