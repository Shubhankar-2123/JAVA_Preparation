package intergerSort;

import java.util.List;
import java.util.stream.Stream;

public class SortNumber {

	public static void main(String[] args) {
		Stream<Integer> st = List.of(3,4,6,24,62,5,4,43).stream();
		
		st.sorted().forEach(System.out::println);
	
	}

}
