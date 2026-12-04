package utility;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class AcceptChar {

	public static void main(String[] args) {
		BufferedReader br= null;
		
		try {
			br = new BufferedReader(new InputStreamReader(System.in));
			System.out.println("Enter 'q' to quit");
			int i ;
			int intcount=0;
			int charcount=0;
			while((i = br.read()) != 'q') {
				if(i >= 'A' && i <= 'Z' || i >= 'a' && i <= 'z') {
					charcount +=1;
				}
				else if(i >= 48 && i <= 57) {
					intcount += 1;
				}
				System.out.println((char)i);
			}
			System.out.println("Alphabets count is : "+ charcount);
			System.out.println("Digits count is : "+ intcount);

			
		}catch(Exception e) {
			e.printStackTrace();
			
		}finally{
			try {
				br.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}
		
		
		
				
	}

}
