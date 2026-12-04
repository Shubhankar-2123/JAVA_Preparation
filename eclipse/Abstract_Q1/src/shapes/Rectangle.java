package shapes;


import drawInterface.Drawable;

public class Rectangle implements Drawable {
	private int length ;
	private int breadth;

	
	public Rectangle() {
	}

	public Rectangle(int length, int breadth) {
		this.length = length;
		this.breadth = breadth;
	}

	@Override
	public void drawShape() {
		// TODO Auto-generated method stub
		System.out.println("Drawing Rectangle");
	}

	@Override
	public void calculateArea() {
		// TODO Auto-generated method stub
		System.out.println("Area of Rectangle : "+ length * breadth);
	}

}
