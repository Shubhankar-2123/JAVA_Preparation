package stringLongest;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public class LongestString {

	public static void main(String[] args) {
		Stream<String> st = List.of("Askfg","mom", "Ayufv","Aiygf","sjurhg","A").stream();
		
		st.sorted((a,b)-> b.length()- a.length() ).limit(1).forEach(System.out::println);
	}
}
