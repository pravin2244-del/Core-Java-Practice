package Exception_Handling;

public class Exceptions {
	
	public static void main(String[] args)
	{
		int amount = 100000;
		
		try
		{
			if(amount<=90000)
			{
			 throw new Exception("Insuficient balance");
			}
			else
			{
				System.out.println("congrgulations for new I_phone");	
		   }
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		
		System.out.println("Thanktou to buy a Iphone");
		
	}

}
