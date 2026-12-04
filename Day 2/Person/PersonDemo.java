public class PersonDemo{
	public static void main(String [] args){
		Address p = new Address("123,ganesh colony karvenagar","Pune","Maharashatra",411004);
		Address c = new Address("45/A , Sharada Society,Dadar","Mumbai","Maharashatra",400004);
		Person p1 = new Person("Sachin",23,04,2005,p,c);
		p1.display();
	}
}