package StreamApi_Practice;

public class AnonomusclasswithConsumer {
	
	public static void main(String[] args)
	{
		Consumer cons =  new Consumer() {
			public void run()
			{
				System.out.println("run milkha run...");
			}
			
			public void fun()
			{
				System.out.println("enjoy your life...");
			}
		};
		
	cons.run();
	}

}

interface Consumer
{
	void run();
	
	void fun();
}
