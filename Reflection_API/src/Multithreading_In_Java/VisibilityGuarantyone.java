package Multithreading_In_Java;

public class VisibilityGuarantyone {
	
	public static void main(String[] args)
	{
	 /*
	  * this code did not show any output
	  * because in this code we shows the visibility problem of threads.
	  */
		
		Commanresource  cm = new Commanresource();
		
		Thread t1 = new Thread(()->{
			
			cm.Reder();
		});
		
		Thread t2 = new Thread(()->{
			
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		});
		
		t1.start();
		t2.start();
	}

}
class Commanresource 
{
	boolean flag = true;
	
	public void Reder()
	{
		while(flag)
		{
			
		}
		
		System.out.println("Reader stops the reading..............");
	}
	
	public void Writer()
	{
		flag = false;
	}
}