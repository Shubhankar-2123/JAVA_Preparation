package app;

import java.util.Arrays;

public class MyThreadLambdaPrimeDemo {

	public static void main(String[] args) {
		Thread t = new Thread(()->{
			boolean [] list = new boolean[100+1];
			Arrays.fill(list, true);
			
			list[0]=false;
			list[1] =false;
			
			for(int i = 2 ;i <= 100/i ; i ++) {
				if(list[i]) {
					for(int j = i ;j <=100 ;j=j+i) {
						list[j]=false;
					}
				}
				
			}
			for(int i = 0;i <=100;i++) {
				if(list[i]) {
					System.out.println(i);
				}
			}
		}); 
		t.start();
	}

}
