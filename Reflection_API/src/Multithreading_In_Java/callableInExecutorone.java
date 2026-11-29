package Multithreading_In_Java;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class callableInExecutorone {
	
	
	public static void main(String[] args) throws InterruptedException, ExecutionException
	{
		
		Callable<Integer> c1 = ()->{
			
			Thread.sleep(10000);
			return 20+40;
		};
		
         Callable<Integer> c2 = ()->{
			
			Thread.sleep(10000);
			return 200+40;
		};
		
		ExecutorService ex = Executors.newFixedThreadPool(2);
		
		System.out.println("Getting values.....");
		
		Future<Integer> f = ex.submit(c1);
		
		Future<Integer> f2 = ex.submit(c2);
		
		System.out.println(f.get());
		
		System.out.println(f2.get());
		
		ex.shutdown();
		
		
		
		
	}

}
