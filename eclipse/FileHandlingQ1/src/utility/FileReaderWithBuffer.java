
package utility;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.InputStreamReader;

public class FileReaderWithBuffer {

	public static void main(String[] args) {
		String source = null;
		BufferedReader br= null;
		FileReader fr = null;
		try {
			br = new BufferedReader(new InputStreamReader(System.in));
			source = br.readLine();
			File f = new File(source);
			if(f.exists()) {
				if(f.isDirectory()) {
					File [] files = f.listFiles();
					for(File file : files) {
						System.out.println(file.getName());
					}
				}else if(f.isFile()) {
					int i;
					long size = f.length();
					if (size > 25 ) {
						br = new BufferedReader(new FileReader(f));
						while((i = br.read())!= -1) {
							System.out.println((char)i);
						}
					}else {
						fr =new FileReader(f);
						while((i = fr.read())!=-1) {
							System.out.println((char)i);
						}
					}
				}
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
