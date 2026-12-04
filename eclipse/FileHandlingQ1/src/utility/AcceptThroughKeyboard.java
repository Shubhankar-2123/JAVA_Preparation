package utility;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;

public class AcceptThroughKeyboard {

	public static void main(String[] args) {
		BufferedReader br =null;
		FileWriter  fw=null;
		FileReader fr=null;
		
		
		try {
			br = new BufferedReader(new InputStreamReader(System.in));
			System.out.println("Enter File Name");
			String name = br.readLine();
			fw = new FileWriter(name + ".txt",true);
			fr = new FileReader(name + ".txt");
			String i;
			System.out.println("Enter File Data & Enter quit to Stop");
			while (!((i = br.readLine()).equals("quit"))) {
				fw.write(i + "\n");
			}
			fw.close();
			int j = 0;
			while ((j = fr.read()) != -1) {
				System.out.print((char) j);
			}
			
		} catch (IOException e) {
			e.printStackTrace();
		} finally {

			try {
				fr.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}

	}

}
