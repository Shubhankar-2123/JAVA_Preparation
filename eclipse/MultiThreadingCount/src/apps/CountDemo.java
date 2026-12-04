package apps;

import utility.CountDown;

public class CountDemo {

	public static void main(String[] args) {
		
		CountDown j1 = new CountDown("First",20);
		CountDown j2 = new CountDown("Second",20);
		CountDown j3 = new CountDown("Third",20);
		
		System.out.println("Counting down task begins ....");
		j1.getT().start();
		j2.getT().start();
		j3.getT().start();
		
		try {
			j1.getT().join();
			j2.getT().join();
			j3.getT().join();
		}
		catch(InterruptedException e) {
			e.printStackTrace();
		}
		
		System.out.println("Counting down task ends ......");
	}

}
