package Revisionone;

import java.util.ArrayList;

public class ContainsMethod {
	
	public static void main(String[] args)
	{
		ArrayList<String> list = new ArrayList<String>();
		
		list.add(new String("pravin"));
		
		list.add(new String("kohali"));
		
		list.add(new String("Hardik"));
		
		System.out.println(list);
		
		System.out.println(list.contains(new String("pravin")));
		
		System.out.println(list.contains(new String("mohan")));
		
	}

}
