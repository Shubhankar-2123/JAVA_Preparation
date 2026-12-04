package utility;

public class InvalidColorException extends Exception {
	
	private static String msg;
	
	public InvalidColorException() {
		msg = "Invalid range of rgb.";
	}
	
	public InvalidColorException(String m) {
		msg = m;
	}
	public String getMessage() {
		return msg;
	}
	public String toString() {return "Invalid! "+ msg;}
}
