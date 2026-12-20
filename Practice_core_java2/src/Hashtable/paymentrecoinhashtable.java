package Hashtable;

import java.util.Hashtable;

public class paymentrecoinhashtable {
	
	public static void main(String[] args) throws InterruptedException
	{
		Hashtable<Integer,String> records = new Hashtable<Integer,String>();
		
		Thread  t1 = new Thread(()->{
			
			records.put(101,"payments successful...");
		});
		
		Thread t2 = new Thread(()->{
			
			records.put(102, "payments pending..");
		});
		
		Thread t3 = new Thread(()->{
			records.put(103, "payment failed....");
		});
		
		
		t1.start();
		t2.start();
		t3.start();
		
		t1.join();
		t2.join();
		t3.join();
		
		System.out.println("payments records:"+records);
		
	}

}
