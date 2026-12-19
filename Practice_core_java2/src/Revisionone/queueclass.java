package Revisionone;

import java.util.PriorityQueue;
import java.util.Queue;

public class queueclass {
	
	public static void main(String[] args)
	{
		Queue<Integer> queue = new PriorityQueue<Integer>();
		
		//queue.add(null);
		//queue.add(null);
		queue.add(10);
		queue.add(10);
		queue.add(10);
		queue.add(11);
		queue.add(12);
		queue.add(13);
		
		System.out.println(queue);
		
		System.out.println(queue.peek());
		
		System.out.println(queue.poll());
		
		System.out.println(queue);
		
		System.out.println(queue.offer(18));
		
		System.out.println(queue);
		
		
	}

}
