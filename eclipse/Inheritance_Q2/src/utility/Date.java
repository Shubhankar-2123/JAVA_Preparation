package utility;


public class Date{
	private int dd;
	private int mm;
	private int yy;

	
	public Date(){
	
		
	}
	
	public Date(int d,int m,int y){
		
		dd = d;
		mm = m;
		yy = y;
	}
	public void display(){
//		System.out.println("Object count: "+count);
		System.out.println(dd+"/"+mm+"/"+yy);
		
	}
	
	public void display(char ch){
		System.out.println(dd+""+ch+mm+ch+yy);
		
	}
	
}