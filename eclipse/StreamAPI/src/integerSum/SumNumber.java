package integerSum;

import java.util.List;
import java.util.stream.Stream;

public class SumNumber {

	public static void main(String[] args) {
		Stream<Integer> st = List.of(3,4,6,24,62,5,4,43).stream();
		 
		System.out.println(st.reduce(0,(a,b)-> a+b));
	
	}

}
