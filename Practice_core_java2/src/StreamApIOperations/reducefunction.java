package StreamApIOperations;

import java.util.List;

public class reducefunction {
	
	public static void main(String[] args)
	{
		List<Integer> salary = List.of(5000,25000,40000,20000);
		
		int total = salary.stream()
		 .reduce(0, (a, b) -> a + b);
		
		System.out.println("Total_salary:"+total);
	}

}
