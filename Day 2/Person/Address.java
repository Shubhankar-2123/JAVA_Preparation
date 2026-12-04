public class Address{
	private String area;
	private String city;
	private String state;
	private int pincode;

	public Address(){
		area = "";
		city = "";
		state = "";
		pincode = 0;
	}
	public Address(String a , String c, String s, int p){
		this.area = a;
		this.city = c;
		this.state = s;
		this.pincode = p;
		
	}
	public void display(){
		System.out.println(area+","+city+","+state+","+pincode);
	}
}