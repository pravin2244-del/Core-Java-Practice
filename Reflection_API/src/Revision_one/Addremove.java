package Revision_one;

import java.util.ArrayList;

public class Addremove {
	
	public static void main(String[] args)
	{
	    Doremon dora = new Doremon();
	    
	    try {
			dora.Addremove();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}

class Doremon
{
	ArrayList<Integer> arr = new ArrayList<Integer>();
	
	int counter = 0;
	
	public void Addremove() throws InterruptedException
	{
		while(true)
		{
			System.out.println("update the size:"+arr.size());
			
			if(arr.size()<10)
			{
				System.out.println("adding the element..");
				Thread.sleep(2000);
				
				arr.add(++counter);
				
				System.out.println("adding the element:"+counter);
			}
			
			else
			{
				System.out.println("Remove the elements size is full");
				Thread.sleep(1000);
				
				System.out.println("Elements removing:"+arr.remove(0));
			}
			
			
		}
	}
	
	
}
