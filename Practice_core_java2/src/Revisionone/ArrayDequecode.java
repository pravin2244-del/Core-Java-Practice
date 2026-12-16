package Revisionone;

import java.util.ArrayDeque;

public class ArrayDequecode {
	
	public static void main(String[] args)
	{
		ArrayDeque<Integer> ad = new ArrayDeque<Integer>();
	
		ad.add(12);
		ad.add(12);
		ad.add(14);
		ad.add(15);
		
		System.out.println(ad);
		
		System.out.println(ad.offer(110));
		
		System.out.println(ad);
		
		System.out.println(ad.pollFirst());
		
		System.out.println(ad.offerFirst(201));
		
		System.out.println(ad);
		
		
		
		
	}

}
