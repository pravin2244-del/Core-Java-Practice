package Revision_n;

import java.util.PriorityQueue;

public class queuebehaviour {
	
	public static void main(String[] args)
	{
		PriorityQueue<Integer> queue = new PriorityQueue<Integer>();
		
		queue.add(10);
		queue.add(11);
		queue.add(12);
		queue.add(13);
		
		System.out.println(queue);
		
		System.out.println(queue.peek());
		
		System.out.println(queue.poll());
		
		
	}

}
