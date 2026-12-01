package Multithreading_In_Java;

import java.util.ArrayList;

public class AddRemovemethodinMutualsyn {
	
	
	public static void main(String[] args) throws InterruptedException
	{
		School sc = new School();
		
		sc.addRemove();
	}

}

class School
{
	ArrayList<Integer> arr = new ArrayList<Integer>();
	
	int counter=0;
	
	public void addRemove() throws InterruptedException
	{
		while(true)
		{
			System.out.println("update the size:"+arr.size());
			if(arr.size()<3)
			{
				System.out.println("adding the element:");
				Thread.sleep(3000);
			    arr.add(++counter);
			    
			    System.out.println("added the element:"+counter);
			    
			    //System.out.println("bug:"+arr.size());
			}
			
			else
			{
				System.out.println("remove the element as size is greater than 3:");
				
				Thread.sleep(1000);
				
				System.out.println("removed element:"+arr.remove(0));
			}
		}
	}
	
	
}
