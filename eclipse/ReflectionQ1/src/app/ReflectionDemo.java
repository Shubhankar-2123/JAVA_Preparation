package app;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public class ReflectionDemo {

	public static void main(String[] args) throws Exception{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		Class cname = Class.forName(br.readLine());
		
		Constructor [] con = cname.getConstructors();
		
		for(Constructor c: con) {
			System.out.println(c);
		}
		
		
		System.out.println("---------------------------------------------------------");
		Method [] method = cname.getMethods(); 
		
		
		for(Method m : method ) {
			System.out.println(m);
		}
		
		System.out.println("---------------------------------------------------------");
		Class [] inter = cname.getInterfaces();
		for(Class m : inter ) {
			System.out.println(m);
		}
		System.out.println("---------------------------------------------------------");

		Package  pack = cname.getPackage();
		System.out.println(pack);
		
		System.out.println("---------------------------------------------------------");
		Class sup = cname.getSuperclass();
		System.out.println(sup);
		System.out.println("---------------------------------------------------------");
		
		int n = cname.getModifiers();
		if(Modifier.isAbstract(n)) {
			System.out.println("Class is Abstract");
			
		}else if(Modifier.isFinal(n)) {
			System.out.println("Class is Final");
		}
	}
	

}
