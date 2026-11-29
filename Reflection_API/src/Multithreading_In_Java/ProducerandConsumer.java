package Multithreading_In_Java;

import java.util.ArrayList;

public class ProducerandConsumer {
	
	public static void main(String[] args)
	{
		Sharedresource sh = new Sharedresource();
		
		Thread pd = new Thread(()->{
			while(true)
			{
				try {
					sh.producer();
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				
			}
			
		});
		
		Thread ct = new Thread(()->{
			while(true)
			{
				try {
					sh.consumer();
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			
		});
		
		pd.start();
		ct.start();
	}

}

class Sharedresource
{
 
  ArrayList<Integer> arr = new ArrayList<Integer>();
  
  int counter =1;
  
  public synchronized void producer() throws InterruptedException
  {
  
  while(arr.size()>=10)
  {
	 System.out.println("memory full...enetring the waiting stage"); 
	 wait();
  }
  
    System.out.println("producing element..");
    
    arr.add(counter);
    counter++;
    System.out.println("notify consumer");
    notify();
  }
  
  public synchronized void consumer() throws InterruptedException
  {
	  while(arr.isEmpty())
	  {
		  System.out.println("memeory is empty.. enetering the waiting stage");
		  wait();
	  }
	  
	  System.out.println("removing the element:");
	  
	  System.out.println(arr.remove(0));
	  System.out.println("notifying producer");
	  notify();
  }
	
	
}
