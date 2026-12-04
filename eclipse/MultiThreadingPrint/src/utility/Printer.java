package utility;

public class Printer implements Runnable {
	
	private String msg;
	private Thread t;
	
	
	
	public Printer(String msg) {
		this.msg = msg;
		this.t = new Thread(this);
	}



	@Override
	public void run() {
		print(msg);
	}



	public Thread getT() {
		return t;
	}




	public  void print(String msg) {
		
		synchronized (System.out) {
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
			System.out.print("["+msg);
			
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println("]");
		}
		
	}

}
