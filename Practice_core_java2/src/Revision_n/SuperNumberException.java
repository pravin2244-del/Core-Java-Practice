package Revision_n;

public class SuperNumberException {
	
	public static void main(String[] args)
	{
		int num = 121;
		
		try
		{
			if(num%2==0 && num%3==0)
			{
				System.out.println("Its a super number man");
				
			}
			
			else
			{
				
				throw new Exception("it's a normal number man");
			}
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		
		finally
		{
			System.out.println("******8************");
		}
		
		
	}

}
