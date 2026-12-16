package Revisionone;

import java.util.List;

public class AddMissingelementsone {
	
	public static void main(String[] args)
	{
		List<Integer> arr = List.of(10,11,12,20);
		
		int Lowest = 10;
		int Highest = 20;
		
		for(int i=Lowest;i<Highest;i++)
		{
			if(arr.contains(i))
			{
				
			}
			else
			{
				System.out.println(i);
			}
		}
		
	}

}
