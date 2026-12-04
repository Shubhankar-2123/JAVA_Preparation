public class Line{
	private Point p1 ;
	private Point p2 ;
	

	
	public Line(){};
	public Line(Point p1,Point p2){
		this.p1 = p1;
		this.p2 = p2;
		
	}
	public void display(){
		System.out.print("Line: ");
		p1.display();
		p2.display();
		System.out.println();
		
	}
}