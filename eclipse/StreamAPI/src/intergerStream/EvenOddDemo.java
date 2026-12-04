

package intergerStream;
import java.util.List;
import java.util.stream.Stream;
public class EvenOddDemo {

	public static void main(String[] args) {
		Stream<Integer> st = List.of(1,2,3,4,5,6,7,8).stream();
		
		st.filter(s-> s%2==0).forEach(System.out::println);
		
		
	}

}
