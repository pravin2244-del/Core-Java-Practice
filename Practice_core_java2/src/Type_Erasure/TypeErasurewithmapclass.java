package Type_Erasure;

import java.util.HashMap;

public class TypeErasurewithmapclass {
	
	public static void main(String[] args)
	{
		
		HashMap<Integer,Integer> map = new HashMap<Integer,Integer>();
		
		HashMap<String,String> map2 = new HashMap<String,String>();
		
		System.out.println(map.getClass().equals(map2.getClass()));
		
		
	}

}
