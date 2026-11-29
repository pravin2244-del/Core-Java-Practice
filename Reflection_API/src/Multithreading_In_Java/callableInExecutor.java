package Multithreading_In_Java;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class callableInExecutor {
	
	public static void main(String[] args) throws InterruptedException, ExecutionException
	{
		Callable<String> ca = ()->{
			return "PUNE";
		};
		
		
		ExecutorService ex = Executors.newSingleThreadExecutor();
		
		Future<String> f = ex.submit(ca);
		
		System.out.println(f.get());
		
		ex.shutdown();
		
		
	}

}
