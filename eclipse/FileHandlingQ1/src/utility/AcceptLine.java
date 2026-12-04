package utility;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class AcceptLine {
	
	public static void main(String[] args) {
		BufferedReader br= null;
		
		try {
			br = new BufferedReader(new InputStreamReader(System.in));
			System.out.println("Enter 'quit' to quit");
			String line ;
			int max = 0;
			String maxLine = "";
			while(!((line = br.readLine()).equals("quit"))) {
				
				if(max < line.length()) {
					max = line.length();
					maxLine = line;
				}
				
				System.out.println(line);
			}
			System.out.println("Longest line is : "+maxLine);

			System.out.println("No. of char in longest line are : "+max);

			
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
