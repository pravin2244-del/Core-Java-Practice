package Revisionone;

import java.util.HashSet;
import java.util.List;

public class RemoveDuplicateelements {
	
	public static void main(String[] args)
	{
		List<Integer> list = List.of(11,11,11,12,12,22,22,33,33);
		
		System.out.println(list);
		
		HashSet<Integer> set = new HashSet<Integer>();
		
		set.addAll(list);
		
		System.out.println(set);
		
		
	}

}
