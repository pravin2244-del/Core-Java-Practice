package Revision_n;

import java.util.HashSet;
import java.util.List;

public class MethodsOfHashset {
	
	public static void main(String[] args)
	{
		List<Integer> list = List.of(12,11,1,2,3,4,3,2,3,4,11,12,30,22);
		
		HashSet<Integer> set = new HashSet<Integer>();
		
		set.addAll(list);
		
		System.out.println(set);
		
		System.out.println(set.contains(12));
		
		System.out.println(set.containsAll(List.of(1,11,12,2,3)));
	}

}
