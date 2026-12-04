package utility;

public class Color{
	private int red;
	private int green;
	private int blue;

	public Color(){}
	public Color(int r,int g,int b) throws InvalidColorException{
		
		if(r < 0 || r > 255 || g < 0 || g > 255 || b < 0 || b > 255) {
			throw new InvalidColorException("Coulur not in range .");
		}else {
			if(r>=0 && r<=255){
				red = r;
			}
			if(g>=0 && g<=255){
				green = g;
			}
			if(b>=0 && b<=255){
				blue = b;
			}
		}
	}
	public void displayColor(){
		if(red == 0 && green == 0 && blue == 0){
			System.out.println("Black");
		}else if(red == 255 && green == 255 && blue == 255){
			System.out.println("White");
		}else if(red == 255 && green == 0 && blue == 0){
			System.out.println("Red");
		}else if(red == 0 && green == 255 && blue == 0){
			System.out.println("Green");
		}else if(red == 0 && green == 0 && blue == 255){
			System.out.println("Blue");
		}else{
			System.out.println("RGB Shade.");
		}
	}
}