package StreamApi_Practice;

public class Anonomusclass {
	
	public static void main(String[] args)
	{
		I_Demo demo = new I_Demo() {
			
			public void study(String s)
			{
			  System.out.println("My friend  is genious....");
			}
			
			public void reading()
			{
				System.out.println("reading habbit is making some sense...");
			}
		};
		
		demo.reading();
		demo.study("pravin");
	}

}

interface I_Demo
{
     void study(String s);
     
     void reading();
	
}
