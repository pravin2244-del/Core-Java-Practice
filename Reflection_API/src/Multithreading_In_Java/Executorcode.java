package Multithreading_In_Java;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Executorcode {
	
	public static void main(String[] args)
	{
		
	    Runnable run =()->{
	    	
	    	for(int i=1;i<=10;i++)
	    	{
	    		try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
	    		
	    	  System.out.println(Thread.currentThread().getName()+":"+i);
	    		
	    	}
	    };
	    
	    Runnable run2 = ()->{
	    	for(int i=11;i<=20;i++)
	    	{
	    		try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
	    		
	    		System.out.println(Thread.currentThread().getName()+":"+i);
	    	}
	    };
	    
	    Runnable run3 = ()->{
	    	for(int i=21;i<=30;i++)
	    	{
	    		try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
	    		
	    		System.out.println(Thread.currentThread().getName()+":"+i);
	    	}
	    };
	    
	   ExecutorService ex = Executors.newFixedThreadPool(2);
	    
	   ex.execute(run);
	   ex.execute(run2);
	   ex.execute(run3);
	   
	   ex.shutdown();
	    
	}

}
