package StreamApIOperations;

import java.util.List;

public class printonlyuniquenumber {
	
	public static void main(String[] args)
	{
		List<Integer> list = List.of(10,10,20,20,30,30,44,44,45,45,18,18);
		
		list.stream()
		     .distinct()
		     .forEach(i->{System.out.println(i);});
		
		
		
		     
		
	}

}
