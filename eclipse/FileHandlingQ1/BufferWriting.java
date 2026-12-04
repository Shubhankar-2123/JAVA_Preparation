package buffering;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class BufferWriting {

	public static void main(String[] args) throws IOException{
		BufferedWriter bw = new BufferedWriter(new FileWriter("D:/myfiles/buffer.txt",true));
		
		bw.write("this is test file");
		bw.newLine();
		bw.write("created using buffering");
		bw.newLine();
		bw.write("improves performance");
		
		//bw.flush();	
		bw.close();
		System.out.println("stream close (data flushed)");

	}

}
