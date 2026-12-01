package Multithreading_In_Java;

public class VisibilityGuarantythree {
	
	public static void main(String[] args)
	{
		SameVariable sv = new SameVariable();
		
		Thread one = new Thread(()->{
			
			sv.read();
		});
		
		Thread two = new Thread(()->{
			
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				
				e.printStackTrace();
			}
			
			sv.write();
		});
		
		one.start();
		two.start();
	}

}

class SameVariable
{
	volatile boolean sword = true;
	
	public void read()
	{
		while(sword==true)
		{
			
		}
		System.out.println("Hey stop the reading....");
	}
	
	public void write()
	{
		sword = false;
	}
}
