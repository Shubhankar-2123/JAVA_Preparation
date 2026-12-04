public class CalcDemo{
	public static void main(String [] args){
		Calc c1 = new Calc();
		c1.display();

		Calc c2 = new Calc(6,8);
		c2.display();
		c2.add();
		c2.sub();
		c2.mul();
		c2.div();
	}
}