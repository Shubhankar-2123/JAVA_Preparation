public class Rectangle{
	private int length ;
	private int breadth;

	public Rectangle(){}
	public Rectangle(int l,int b){
		length = l;
		breadth = b;
	}
	public double calArea(){
		return length * breadth;
	}

}