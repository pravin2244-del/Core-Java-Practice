package Revision_one;

public class NameofAnyThread {
	
	public static void main(String[] args)
	{
		Thread t1 = new Thread(()->{
			
			for(int i=1;i<12;i++)
			{
				System.out.println(i);
			}
		},"Pravins_Thread");
		
		Thread t2 = new Thread(()->{
			for(int i=1;i<22;i++)
			{
				System.out.println("@");
			}
		},"Rohits_Thread");
		
		System.out.println(t1.getName());
		System.out.println(t2.getName());
		
		t1.start();
		t2.start();
	}

}
