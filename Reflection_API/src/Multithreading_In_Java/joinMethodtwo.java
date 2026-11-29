package Multithreading_In_Java;

public class joinMethodtwo {
	
	public static void main(String[] args)
	{
		Thread_1 t1 = new Thread_1();
		
		t1.start();
		try {
			t1.join();
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
		
		System.out.println("RavanRajya:");
	}

}

class Thread_1 extends Thread
{
	public void run()
	{
		for(int i=0;i<10;i++)
		{
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
					e.printStackTrace();
			}
			
			if(i%2==0)
			{
				System.out.println("evenNumber:"+i);
			}
			
			else
			{
				System.out.println("Oddnumber:"+i);
			}
		}
	}
}
