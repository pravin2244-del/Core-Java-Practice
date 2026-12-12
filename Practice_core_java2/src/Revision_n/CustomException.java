package Revision_n;

public class CustomException {
	
	public static void main(String[] args)
	{
		int age = 20;
		
		try
		{
			if(age<=30)
			{
				throw new InvalidageException("your small");
			}
			else
			{
				System.out.println("your count in");
			}
		}
		
		catch( InvalidageException ex)
		{
			ex.printStackTrace();
		}
	}

}

class InvalidageException extends Exception
{
	public InvalidageException(String s)
	{
		super(s);
	}
}
