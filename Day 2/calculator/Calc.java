public class Calc{
	private int no1;
	private int no2;

	public Calc(){}
	public Calc(int n1,int n2){
		no1 = n1;
		no2 = n2;
	}

	public void display(){
		System.out.println("No.1: "+no1+" , "+"No.2: "+no2);
	}

	public void add(){
		System.out.println("Addition of two no. is: "+ (no1 + no2));

	}
	public void sub(){
		System.out.println("Substraction of two no. is: "+ (no1 - no2));

	}
	public void mul(){
		System.out.println("Multipication of two no. is: "+ (no1 * no2));

	}
	public void div(){
		if(no2 != 0){
			System.out.println("division of two no. is: "+ (no1 / no2));
		}else{
			System.out.println("Cannot Divide by Zero.");
		}

	}
}