public class PointDemo{
	public static void main(String [] args){
		Point p1= new Point();
		p1.display();
		Point p2 = new Point(10,20);
		p2.display();
		Point p3 = new Point(50,60);
		p2.display();
		Point p4 = new Point(100,110);
		p2.display();
		System.out.println();
		Line l1 = new Line(p1,p2);
		l1.display();

		Triangle t1 = new Triangle(p1,p2,p3);
		t1.display();
		
		Rectangle r1 = new Rectangle(p1,p2,p3,p4);
		r1.display(); 
	}
}