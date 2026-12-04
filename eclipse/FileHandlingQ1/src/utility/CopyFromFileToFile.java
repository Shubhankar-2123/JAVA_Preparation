package utility;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;

public class CopyFromFileToFile {

	public static void main(String[] args) {
		BufferedReader br = null;
		FileReader fr = null;
		FileWriter fw = null;
		
		try {
			
			br = new BufferedReader(new InputStreamReader(System.in));
			System.out.println("Enter File Name");
			String sourceFile = br.readLine();
			String destinationFile = br.readLine();
			fr = new FileReader(sourceFile+".txt");
			fw = new FileWriter(destinationFile+".txt");
			
		
			
			int i;
			while((i =fr.read())!= -1) {
			
				fw.write(i);
				
				
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			try {
				br.close();
				fr.close();
				fw.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}

	}

}
