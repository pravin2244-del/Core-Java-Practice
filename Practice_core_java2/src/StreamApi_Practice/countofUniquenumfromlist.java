package StreamApi_Practice;

import java.util.List;

public class countofUniquenumfromlist {
	
	public static void main(String[] args)
	{
		List<Integer> list = List.of(12,12,12,4,4,4,4,18,18,45,7,7,7);
		
		long l1 = list.stream()
		    .distinct()
		    .count();
		
		System.out.println(l1);
	}

}
