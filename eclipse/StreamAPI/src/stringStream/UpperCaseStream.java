package stringStream;

import java.util.List;
import java.util.stream.Stream;

public class UpperCaseStream {

	public static void main(String[] args) {
		
		Stream<String> str = List.of("tom","mom", "ayufv","aiygf").stream();
		
		str.map(String::toUpperCase).forEach(System.out::println);
	}

}
