package utitility;

import java.io.Serializable;

public class Date implements Serializable{
	private int dd;
	private int mm;
	private int yy;
	private static int count;
	static {
		count = 0;
	}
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
	
	public boolean equals( Object obj) {
		boolean flag = false;
		if(obj instanceof Date) {
			Date d = (Date)obj;
			if(this.dd == d.dd && this.mm == d.mm && this.yy == d.yy) {
				flag = true;
			}
		}
		return flag;
	}
}