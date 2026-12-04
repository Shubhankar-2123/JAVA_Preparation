package app;

import utility.MyThreadImplements;

public class MyThreadImplementDemo {

	public static void main(String[] args) {
		Runnable my = new MyThreadImplements();
		Thread t = new Thread(my);
		t.start();
		for(int i = 0 ;i < 5 ; i ++) {
			System.out.println("Main :"+i);
			try {
				Thread.sleep(500);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

}
