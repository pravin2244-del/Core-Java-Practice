package Multithreading_In_Java;

public class ThreadNamebysetter {
	
	public static void main(String[] args)
	{
		Thread one = new Thread(()->{
			
			for(int i=1;i<=10;i++)
			{
				try {
					Thread.sleep(2000);
				} catch (InterruptedException e) {
					
					e.printStackTrace();
				}
				
			    System.out.println("**********P***********");
				
			}
		});
		
		Thread two = new Thread(()->{
			
			for(int i=11;i<=25;i++)
			{
				try {
					Thread.sleep(1900);
				} catch (InterruptedException e) {
					
					e.printStackTrace();
				}
				
				System.out.println("@@@@@@@@@K@@@@@@");
			}
		});
		
		one.start();
		two.start();
		
		one.setName("Tysarion");
		two.setName("Caraxes");
		
		
	    System.out.println(one.getName());
	    System.out.println(two.getName());
		
	}

}
