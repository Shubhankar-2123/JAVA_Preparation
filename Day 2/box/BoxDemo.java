class BoxDemo{
	public static void main(String [] args){
		Box b1 = new Box();
		b1.display();

		Box b2 = new Box(3,4,5);
		b2.display();
		b2.calculateVolume();
	}
}