package sortList;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public class SortList {

	public static void main(String[] args) {
		Stream<String> st = List.of("Askfg","mom", "Ayufv","Aiygf","sjurhg","A").stream();
		
		st.sorted(Comparator.reverseOrder()).forEach(System.out::println);
	}

}
