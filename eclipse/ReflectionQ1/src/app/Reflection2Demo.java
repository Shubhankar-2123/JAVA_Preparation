package app;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.lang.reflect.Constructor;

public class Reflection2Demo {

	public static void main(String[] args) throws Exception{
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		Class cname = Class.forName(br.readLine());
		
		Constructor con = cname.getConstructor(String.class);

		
		
		Object obj = con.newInstance("Shubhankar");
		
		String str = (String)obj;
		System.out.println(str);
	}

}
