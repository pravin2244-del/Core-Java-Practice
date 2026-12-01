package Multithreading_In_Java;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Schedularinexecutor {
	
	public static void main(String[] args) throws InterruptedException, ExecutionException
	{
		Runnable run1 = ()->{
			
			System.out.println("Any task:");
		};
		
       Runnable run2 = ()->{
			
			System.out.println("wish birthaday to mummy");
		};
		
		ScheduledExecutorService ex = Executors.newSingleThreadScheduledExecutor();
		
		ex.schedule(run1, 10, TimeUnit.SECONDS);
		
		ex.schedule(run2, 20, TimeUnit.SECONDS);
		
		
		
		/*Future<?> f = ex.scheduleAtFixedRate(run2, 5, 10, TimeUnit.SECONDS);
		
		System.out.println(f.get());*/
		
		ex.shutdown();
		
		
		
		
	}

}
