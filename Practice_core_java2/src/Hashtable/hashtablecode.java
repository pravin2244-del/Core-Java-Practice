package Hashtable;

import java.util.Hashtable;

public class hashtablecode {
	
	public static void main(String[] args)
	{
		Hashtable<Integer,String> table = new Hashtable<Integer,String>();
		
		table.put(1, "pravin");
		
		table.put(2,"suresh_raina");
		
		table.put(1,"rohit");
		
		//table.put(2, null);
		
		System.out.println(table);
		
	}
	
}


