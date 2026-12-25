package StreamApIOperations;

import java.util.List;

public class toUppercase {
	
	public static void main(String[] args)
	{
		List<String> name = List.of("porus","rohit","rohan","avinash");
		
		List<String> result=name.stream()
	        .map(i->(i.toUpperCase()))
	        .toList();
		
		System.out.println(result);
		
	}

}
