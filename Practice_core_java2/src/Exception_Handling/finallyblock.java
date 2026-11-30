package Exception_Handling;

public class finallyblock {
	
	public static void main(String[] args)
	{
		int age=24;
		try
		{
			
		
		if(age<30)
		{
			throw new Exception("your not eligible to marrage");
		}
		else
		{
			System.out.println("happy married life");
		}
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		
		finally
		{
			System.out.println("the people  dont cry for one single fish who rules the entire ocean:");
		}
	}

}
