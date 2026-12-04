import utility.person.Person;
import utility.date.Date;
import utility.math.Calculator;
public class Test{
	public static void main(String [] agrs){
		Person p1 = new Person();
		p1.display();

		Date d1 = new Date();
		d1.display();

		Calculator c1 = new Calculator();
		int sum = Calculator.add(2,4);
		int diff = Calculator.sub(10,5);
		System.out.println("Addition of 2 numbers is : "+sum);
		System.out.println("Subtraction of 2 numbers is : "+diff);
	}

}