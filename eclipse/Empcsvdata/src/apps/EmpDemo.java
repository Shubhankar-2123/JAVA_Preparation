package apps ;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.nio.file.Files;
import java.nio.file.Path;

public class EmpDemo {

	public static void main(String[] args) throws Exception {
		
		Files.lines(Path.of("empcsvdata.txt"))
		.map(s->{
			String [] str = s.split(",");
			Emp e = new Emp(Integer.parseInt(str[0]),str[1],str[2],Float.parseFloat(str[3]),str[4]);
			return e;
		})
		.forEach(System.out::println);
		
		
		
	
	}

}
