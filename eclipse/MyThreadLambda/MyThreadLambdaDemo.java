package app;

public class MyThreadLambdaDemo {

	public static void main(String[] args) {
		Thread t = new Thread(()->{
			for(int i = 1 ;i <= 100 ; i ++) {
				if(i%3==0 || i % 5==0) {
					System.out.println("SubClass :"+i);
//					Thread.sleep(500);
				}
			}
		}); 
		t.start();
	}

}
