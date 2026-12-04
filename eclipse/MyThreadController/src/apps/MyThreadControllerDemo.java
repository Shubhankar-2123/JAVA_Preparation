package apps;

import utility.MyThreadController;

public class MyThreadControllerDemo {

	public static void main(String[] args) {
		MyThreadController m = new MyThreadController();
		m.getT().start();
	}

}
