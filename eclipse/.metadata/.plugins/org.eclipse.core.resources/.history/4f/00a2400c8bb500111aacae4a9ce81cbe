package utility;

public class MyThreadController implements Runnable {

	private Thread t;
	public MyThreadController() {
		t = new Thread(this);
	}
	
	
	public Thread getT() {
		return t;
	}


	

	public void run() {
		for(int i = 0 ;i < 5 ; i ++) {
			System.out.println("SubClass :"+i);
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

}
