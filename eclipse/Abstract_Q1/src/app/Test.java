package app;

import drawInterface.Drawable;
import shapes.Circle;
import shapes.Rectangle;
import shapes.Triangle;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Drawable [] d1 = new Drawable[3];
		
		d1[0] = new Rectangle(4,5);
		d1[1] = new Circle(5);
		d1[2] = new Triangle(6,10);
		
		for(Drawable d : d1 ) {
			d.drawShape();
			d.calculateArea();
			
		}
	}

}
