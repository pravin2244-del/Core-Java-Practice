package Revision_n;

import java.util.ArrayList;

public class arraylistone {
	
	public static void main(String[] args)
	{
		ArrayList<Integer> list = new ArrayList<Integer>();
		
		list.add(12);
		list.add(10);
		list.add(22);
	    list.add(24);
	    
	    System.out.println(list);
	    
	    list.set(1, 264);
	    
	    System.out.println(list);
	    
	    list.add(3, 123);
		
	}

}
