package StreamApIOperations;

import java.util.List;

public class duplicateToUniquelist {
	
	public static void main(String[] args)
	{
		List<Integer> list = List.of(7,7,18,18,45,45,63,63,93,93);
		
		List<Integer> uniquelist = list.stream()
				                       .distinct()
				                       .toList();
				
		System.out.println("UniqueList:"+uniquelist);
		
	}

}
