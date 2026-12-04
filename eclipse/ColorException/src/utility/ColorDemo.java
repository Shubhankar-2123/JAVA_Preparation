package utility;

public class ColorDemo{
	public static void main(String [] args){
//		Color c1 = new Color();
//		c1.displayColor();
		try {
//			Color c2 = new Color(255,255,255);
//			c2.displayColor();
//			Color c3 = new Color(255,0,0);
//			c3.displayColor();
//			Color c4 = new Color(0,255,0);
//			c4.displayColor();
//			Color c5 = new Color(0,0,255);
//			c5.displayColor();
			Color c6 = new Color(300,-2,256);
			c6.displayColor();
		}catch(InvalidColorException e) {
			e.printStackTrace();
			System.out.println(e);
		}
	}
}