package IntegerGreaterThan;

import java.util.List;
import java.util.stream.Stream;

public class GreaterThan {

	public static void main(String[] args) {
		
		Stream<Integer> st = List.of(3,4,6,24,62,5,4,43).stream();
		
		st.filter(s -> s>5).limit(1).forEach(System.out::println);
	}

}
