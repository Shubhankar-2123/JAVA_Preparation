package stringStart;

import java.util.List;
import java.util.stream.Stream;

public class StartWith {

	public static void main(String[] args) {
		Stream<String> str = List.of("Askfg","mom", "Ayufv","Aiygf","sjurhg","A").stream();
		
		System.out.println(
				str.filter(s-> s.startsWith("A"))
				.count()
				);
	
	}

}
