package app;

import java.io.BufferedReader;
import java.io.FileReader;
public class MainDemo {

	public static void main(String[] args)throws Exception {
		
		BufferedReader br=null ;
		
		br = new BufferedReader(new FileReader("logfile.txt"));
		
		
			
		br.close();
	}

}
