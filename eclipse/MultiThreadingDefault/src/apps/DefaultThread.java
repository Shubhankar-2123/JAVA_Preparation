package apps;

public class DefaultThread extends Thread {

	public static void main(String[] args) {
		Thread t = new Thread();
		System.out.println(t.currentThread());
		System.out.println(t.getPriority());
		
		
		
	}

}
