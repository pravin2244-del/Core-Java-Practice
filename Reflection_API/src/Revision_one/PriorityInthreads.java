package Revision_one;

public class PriorityInthreads {
	
	public static void main(String[] args)
	{
		Thread t2 = new Thread(()->{
			
			for(int i=1;i<20;i++)
			{
				System.out.println("KingKohali");
				
				try {
					Thread.sleep(2000);
				} catch (InterruptedException e) {
					
					e.printStackTrace();
				}
			}
		});
		
		Thread t3 = new Thread(()->{
			
			for(int i=1;i<20;i++)
			{
				System.out.println("HitmanRohit");
				
				try {
					Thread.sleep(2000);
				} catch (InterruptedException e) {
					
					e.printStackTrace();
				}
			}
		});
		
		System.out.println(t2.getPriority());
		
		System.out.println(t3.getPriority());
		
		System.out.println("===============================================");
		
		t2.setPriority(9);
		
		t3.setPriority(1);
		
		t2.start();
		t3.start();
	}

}
