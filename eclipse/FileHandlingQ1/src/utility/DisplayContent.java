package utility;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class DisplayContent {
	public static void main(String [] args) {
		
		
		BufferedReader br = null;
		FileReader fr = null;
		try {
			br = new BufferedReader(new InputStreamReader(System.in));
			String source = br.readLine();
			fr= new FileReader(source+".txt");
			int i;
			int lineno =0;
			String str = "";
			while((i = fr.read() )!= -1) {
				if(i == '\n') {
					lineno++;
					System.out.println(lineno+". "+str);
					str = "";
				}else {
					str+=Character.toString((char)i);
				}
				

			}
			lineno++;
//			System.out.println(lineno+". "+str);
			
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			try {
				br.close();
				fr.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}
