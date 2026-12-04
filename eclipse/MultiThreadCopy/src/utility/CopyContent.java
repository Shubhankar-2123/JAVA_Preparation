package utility;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CopyContent implements Runnable {

	String source,destination;
	
	
	public CopyContent(String source, String destination) {
		this.source = source;
		this.destination = destination;
	}
	

	public void run() {
		BufferedReader br = null;
		BufferedWriter bw = null;
		try {
			br = new BufferedReader(new FileReader(source+".txt"));
			bw = new BufferedWriter(new FileWriter(destination+".txt"));
			String line;
			while((line = br.readLine())!=null) {
				bw.append(line+"\n");
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			try {
				br.close();
				bw.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

}
