package Multithreading_In_Java;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Executorcodeone {
	
	
	public static void main(String[] args)
	{
		
		Runnable run = ()->{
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
		
          Runnable run4 = ()->{
			
			for(int i=41;i<=50;i++)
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
		
          Runnable run5 = ()->{
			
			for(int i=200;i<=250;i++)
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
		
		
         Runnable run6 = ()->{
			
			for(int i=300;i<=350;i++)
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
		
		
		//ExecutorService ex = Executors.newFixedThreadPool(4);
		
		//ExecutorService ex2 = Executors.newSingleThreadExecutor();
		
		ExecutorService ex = Executors.newCachedThreadPool();
	    
		   ex.execute(run);
		   ex.execute(run2);
		   ex.execute(run3);
		   ex.execute(run4);
		   ex.execute(run5);
		   ex.execute(run6);
		   
		   ex.shutdown();
		
		
		
	
	}

}
