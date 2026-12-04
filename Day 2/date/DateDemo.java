public class DateDemo{
	public static void main(String [] args){
		Date d1 = new Date();
		d1.display();
		d1.display('-');
		d1.isLeapyear();
		Date d2 = new Date(23,4,1900);
		d2.display();
		if(d2.isLeapyear()){
			System.out.println("This is a leap year.");
		}else{
			System.out.println("This is not a leap year.");
		}
	}
}