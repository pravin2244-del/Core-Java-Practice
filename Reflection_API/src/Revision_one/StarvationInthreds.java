package Revision_one;

public class StarvationInthreds {
	
	/*
	 * starvation :- It is the situation when one thread is continuosly waiting
	 *             for resource.
	 *             this condition happens when resorces are not enough.
	 */
	
	public static void main(String[] args)
	{
		Thread t1 = new Thread(()->{
			
		     while(true)
			{
				System.out.println("****");
			}
		});
		
		Thread t2 = new Thread(()->{
				
				for(int i=1;i<50;i++)
				{
					System.out.println(i);
				}
		});
		
		t1.start();
		
		t2.start();
	}

}
