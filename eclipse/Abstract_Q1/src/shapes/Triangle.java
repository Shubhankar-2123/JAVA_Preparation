package shapes;


import drawInterface.Drawable;

public class Triangle implements Drawable {
	private int height ;
	private int base;

	
	public Triangle() {
	}

	public Triangle(int height, int base) {
		this.height = height;
		this.base = base;
	}

	@Override
	public void drawShape() {
		// TODO Auto-generated method stub
		System.out.println("Drawing Triangle");
	}

	@Override
	public void calculateArea() {
		// TODO Auto-generated method stub
		System.out.println("Area of Triangle  "+ height * base* 0.5);
	}

}
