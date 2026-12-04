package app;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;


public class EmailidDemo {

	public static void main(String[] args)throws Exception {
		FileReader fr = new FileReader("emails.txt");
		System.out.println(fr.read());
		BufferedReader br = new BufferedReader(fr);
		Map<String,Integer> map = new HashMap<>();
		String line;
				
		while((line = br.readLine())!= null) {
			String str = line.substring(line.indexOf("@")+1);
			if(map.containsKey(str)) {
				map.put(str, map.get(str)+1);
				
			}else {
				map.put(str,1);
			}
		}
		System.out.println(map);
		map.forEach((k,v)-> System.out.println(k +" = "+v));
		br.close();
		fr.close();
	}

}
