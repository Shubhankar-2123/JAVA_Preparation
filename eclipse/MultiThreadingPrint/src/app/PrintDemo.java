package app;

import utility.Printer;

public class PrintDemo {

	public static void main(String[] args) {
		Printer p1 = new Printer("Your are Awesome");
		Printer p2 = new Printer("Your are someThing");
		Printer p3 = new Printer("Your are nothing ");
		
		p1.getT().start();
		p2.getT().start();
		p3.getT().start();
		
		
		try {
			p1.getT().join();
			p2.getT().join();
			p3.getT().join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

}
