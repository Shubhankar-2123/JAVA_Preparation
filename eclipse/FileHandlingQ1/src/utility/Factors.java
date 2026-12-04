package utility;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Factors {
	public static void main(String[] args) {
		BufferedReader br= null;
		
		try {
			br = new BufferedReader(new InputStreamReader(System.in));
			System.out.println("Note :Enter 'quit' to quit");
			System.out.println("Enter the Number");

			String line ;
			int num ;
//			String maxLine = "";
			while(!((line = br.readLine()).equals("quit"))) {
				
				try {
					num = Integer.parseInt(line);
					for(int i = 1 ;i <= num/2 ;i++) {
						if(num % i == 0)
							System.out.print(i +" , ");
					}
					System.out.print(num);
				}catch(Exception e) {
					System.out.println("Not a Number.");
					
				}
			}
			

			
		}catch(Exception e) {
			System.out.println();
			
		}finally{
			try {
				br.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
			
		}
		
		
		
				
	}




}

