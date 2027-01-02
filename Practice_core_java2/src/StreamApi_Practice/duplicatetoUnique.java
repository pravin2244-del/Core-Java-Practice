package StreamApi_Practice;

import java.util.List;

public class duplicatetoUnique {
	
	public static void main(String[] args)
	{
		List<Integer> list = List.of(11,11,22,22,34,34,45,45,55,55,67,67);
		
		List<Integer> UniqueList = list.stream()
				           .distinct()
				           .toList();
		
		System.out.println("uniquelist:"+UniqueList);
	                       
				
		
	}

}
