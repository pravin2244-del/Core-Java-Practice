package Revision_n;

import java.util.ArrayDeque;

public class BehaviorasStack {
	
	public static void main(String[] args)
	{
		ArrayDeque<Integer> Ad = new ArrayDeque<Integer>();
		
		Ad.push(10);
		Ad.push(11);
		Ad.push(12);
		Ad.push(13);
		Ad.push(14);
		
		System.out.println(Ad);
		
		//behaviour as stack
		
		Ad.addLast(23);
		
		System.out.println(Ad);
		System.out.println(Ad.peekLast());
		
		System.out.println(Ad.pollLast());
		
		
		System.out.println(Ad);
		
		
	}

}
