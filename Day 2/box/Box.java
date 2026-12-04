public class Box{
	private int height;
	private int width;
	private int depth;

	public Box(){}
	public Box(int h ,int w ,int d){
		height = h;
		width = w;
		depth = d;
	}
	public void display(){
		System.out.println("Height: "+height);
		System.out.println("Width: "+width);
		System.out.println("Depth: "+depth);

	}
	public void calculateVolume(){
		System.out.println("Volume of the Box is :"+(height*width*depth));
	}
}