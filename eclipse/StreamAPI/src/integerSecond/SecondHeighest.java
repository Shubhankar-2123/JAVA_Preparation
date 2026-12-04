package integerSecond;

import java.util.List;
import java.util.stream.Stream;

public class SecondHeighest {

	public static void main(String[] args) {
		
		Stream<Integer> st = List.of(3,4,6,24,62,5,4,43).stream();
		
		st.sorted((a,b)->b-a).skip(1).limit(1).forEach(System.out::println);
	
	}

}
