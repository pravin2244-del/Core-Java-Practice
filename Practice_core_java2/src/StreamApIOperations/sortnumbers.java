package StreamApIOperations;

import java.util.Comparator;
import java.util.List;

public class sortnumbers {
	
	public static void main(String[] args)
	{
		List<Integer> num = List.of(264,122,22,222,2222,2);
		
	        num.stream()
				    .sorted(Comparator.reverseOrder())
		            .limit(3)
		            .forEach(System.out::println);
	}

}
