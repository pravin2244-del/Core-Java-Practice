package Revision_one;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CallableInExecutor {
	
	public static void main(String[] args) throws Exception
	{
		
		Callable<Integer> c1 = ()-> {return 21%3;};
		
		//System.out.println(c1.call());
		
		Callable<Integer> c2 = ()-> {return 2+3+4552;};
		
		//System.out.println(c2.call());
		
		ExecutorService ex = Executors.newSingleThreadExecutor();
		
		//Thread.sleep(8000);
		Future<Integer> f= ex.submit(c1);
		
		System.out.println(f.get());
		
		//ExecutorService ex2 = Executors.newSingleThreadExecutor();
		
		Thread.sleep(5000);
		Future<Integer> f2 = ex.submit(c2);
		
		System.out.println(f2.get());
		
		
		ex.shutdown();
		
		
	}

}
