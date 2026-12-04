package app;

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class StudentDemo {

	public static void main(String[] args) {
		Map<Integer,Double> map = new TreeMap<>();
		
	    map.put(1,90.);
	    map.put(2,80.);
	    map.put(32,70.);
	    map.put(45,65.);
	    map.put(153,35.);
	    
	    map.forEach((k,v)->System.out.println(k+" : "+v));
	    
	    
	    System.out.println(map.get(32));
	    
	    map.put(32, 75.);
	    System.out.println(map.get(32));
	    
	    
	    map.remove(32);
	    System.out.println(map.get(32));
	    
	    map.forEach((k,v)->{
	    	double num = 0.;
	    	if(v<num) {
	    		System.out.println(num);
	    	}else {
	    		num = v;
	    	}
	    	});

	}

}
