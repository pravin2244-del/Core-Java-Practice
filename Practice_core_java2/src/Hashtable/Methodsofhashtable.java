package Hashtable;

import java.util.Hashtable;

public class Methodsofhashtable {
	
	public static void main(String[] args)
	{
		Hashtable<Integer,String> table = new Hashtable<Integer, String>();
		
		table.put(1, "virat");
		table.put(2,"Rohit");
		table.put(3,"suraj");
		table.put(4, "Sakshi");
		
		System.out.println(table);
		
		System.out.println(table.size());
		
		System.out.println(table.containsValue("virat"));
		
		System.out.println(table.containsValue("boom"));
		
		System.out.println(table.isEmpty());
		
		System.out.println(table.elements());
		
		System.out.println(table.replace(3, "Hardik"));
		
		System.out.println(table);
		
		System.out.println(table.get(1));
		
		System.out.println(table.remove(4));
		
		System.out.println(table);
	}

}
