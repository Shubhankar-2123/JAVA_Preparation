package utility;

public class CountDown implements Runnable {
	Thread t;
	String name;
	int num;
	
	
	
	public CountDown() {
		super();
		// TODO Auto-generated constructor stub
	}



	public CountDown(String name, int num) {
		this.t = new Thread(this);
		this.num = num;
		this.name = name;
	}
	
	public Thread getT() {
		return t;
	}



	public  void run() {
		while(num > 0) {
			System.out.println(name+" Thread prints : "+num);
			if(this.num== 1) {
				System.out.println(this.name+" object Terminated");
				
				System.out.println("------------------------");
			}
			num--;
			
		}
	}

}
