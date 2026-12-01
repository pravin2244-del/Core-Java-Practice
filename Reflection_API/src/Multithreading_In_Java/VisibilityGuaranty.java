package Multithreading_In_Java;

public class VisibilityGuaranty {
	
	public static void main(String[] args)
	{
		SharedResources sh = new SharedResources();
		
		Thread t1 = new Thread(()->{
			sh.reader();
		});
		
		Thread t2 = new Thread(()->{
			
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
			sh.Writer();
		});
		
		t1.start();
		t2.start();
	}

}

class SharedResources
{
	volatile boolean flag = true;
	
	public void reader()
	{
		while(flag)
		{
			
		}
		
		System.out.println("reader stoped.....");
	}
	
	public void Writer()
	{
		flag = false;
	}
}
