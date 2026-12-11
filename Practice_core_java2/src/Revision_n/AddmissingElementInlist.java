package Revision_n;

import java.util.ArrayList;

public class AddmissingElementInlist {
	
	public static void main(String[] args)
	{
		ArrayList<Integer> list = new ArrayList<Integer>();
		
		list.add(10);
		list.add(20);
		list.add(15);
		list.add(13);
		
		System.out.println(list);
		
		int higest = 20;
		int lowest = 10;
		
		for(int i=0;i<list.size();i++)
		{
			
			if(list.get(i)>higest)
			{
				higest = list.get(i);
			}
			
			if(list.get(i)<lowest)
			{
				lowest = list.get(i);
			}
		}
		
		System.out.println("higest:"+higest);
		System.out.println("lowest:"+lowest);
		
		for(int j=lowest;j<higest;j++)
		{
			if(list.contains(j))
			{
				
			}
			else
			{
				System.out.println(j);
			}
		}
	}

}
