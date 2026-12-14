package Revision_n;

import java.util.HashMap;

public class HashMapInPredefine {
	
	public static void main(String[] args)
	{
		HashMap<Integer,String> map = new HashMap<Integer,String>();
		
		map.put(1,"RCB");
		map.put(2, "Csk");
		map.put(1, "MI");
		
		System.out.println(map);
		
		System.out.println(Integer.valueOf(1).equals(Integer.valueOf(1)));
		
	}

}
