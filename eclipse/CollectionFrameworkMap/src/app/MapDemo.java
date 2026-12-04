package app;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.TreeMap;


public class MapDemo {

	public static void main(String[] args) {
		Map<Integer,String> map = new TreeMap<>();
		
		map.put(12, "tom");
		map.put(26, "rom");
		map.put(3, "yom");
		map.put(48, "som");
		map.put(5, "kom");
		map.put(1, "mom");
		
		System.out.println(map);
		
		
		Set <Entry<Integer,String>> set = map.entrySet();
		
		for(Entry<Integer,String> e : set) {
			System.out.println(e);
		}
	}

}
