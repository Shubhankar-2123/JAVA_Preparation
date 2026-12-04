package app;

import utility.MyThreadExtends;

public class MyThreaDemo {

	public static void main(String[] args) {
		Thread my = new MyThreadExtends();
	
		
		my.start();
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
