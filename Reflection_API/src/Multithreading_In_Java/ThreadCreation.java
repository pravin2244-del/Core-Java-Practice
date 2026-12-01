package Multithreading_In_Java;

public class ThreadCreation {
	
	public static void main(String[] args)
	{
		Thread t = new Thread(()->{
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
			for(int i=1;i<=100;i++)
			{
				if(i%2==0)
				{
					System.out.println("Even:"+i);
				}
				
				else
				{
					System.out.println("Odd:"+i);
				}
				
			}
			
		});
		
		t.start();
	}

}
