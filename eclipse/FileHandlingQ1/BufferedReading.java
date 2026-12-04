
package buffering;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.InputStreamReader;

public class BufferedReading {

	public static void main(String[] args) throws Exception{
		
		//reads from file
		BufferedReader br = new BufferedReader(new FileReader("D:/myfiles/buffer.txt"));
		
		//reads from std input
		//BufferedReader br1 = new BufferedReader(new InputStreamReader(System.in));
		String line;
		 
		//no of read operations
		while(  (line = br.readLine()) != null  )    //reading till end of file
			System.out.println(line);
			 
		br.close();
		System.out.println("File reading completed");
	}

}


