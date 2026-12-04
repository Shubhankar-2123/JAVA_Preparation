package shapes;


import drawInterface.Drawable;

public class Circle implements Drawable {
	private int radius ;
	
	
	public Circle() {
	}
	public Circle(int radius) {
		this.radius = radius;
	}
	@Override
	public void drawShape() {
		// TODO Auto-generated method stub
		System.out.println("Drawing Circle");
	}

	

	@Override
	public void calculateArea() {
		// TODO Auto-generated method stub
		System.out.println("Area of Circle : "+ PI * radius * radius);
	}

}
