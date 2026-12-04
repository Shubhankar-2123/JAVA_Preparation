public class Person{
	private String name;
	private Date bdate;
	private Address padd;
	private Address cadd;

	public Person(){
		this.bdate = new Date();
	}
	public Person(String name,int dd,int mm,int yy,Address padd,Address cadd){
		this.name = name;
		this.bdate = new Date(dd,mm,yy);
		this.padd = padd;
		this.cadd = cadd;
	}

	public void display(){
		System.out.println("Name : "+name);

		System.out.print("Birth date : ");
		bdate.display();
		System.out.print("Present Address : ");
		cadd.display();
		System.out.print("Permanent Address : ");
		padd.display();
		
		


	}
}	