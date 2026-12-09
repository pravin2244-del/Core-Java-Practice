package Revision_one;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

public class SchedulerInExecutor {
	
	public static void main(String[] args) throws InterruptedException
	{
		
		Runnable run = ()->{
			
			for(int i=1;i<20;i++)
			{
				
				System.out.println(i);
			}
		};
		
		Runnable run2 = ()->{
			System.out.println("**************");
		};
		
		Runnable run3 = ()->{
			
			
			
			System.out.println("Nothern");
		
		};
		
		ScheduledExecutorService ex = Executors.newScheduledThreadPool(2);
		
		Thread.sleep(4000);
		ex.execute(run);
		
		ex.execute(run2);
		
		Thread.sleep(5000);
		ex.execute(run3);
		
		ex.shutdown();
		
	}

}
