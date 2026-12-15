package Revision_n;

public class trywithresource {
	
	public static void main(String[] args)
	{
		//Landing land = new Landing();
		
		try(Landing land = new Landing();)
		{
			
			System.out.println("*************");
		}
		
		catch(Exception ex)
		{
		
		}
		
		System.out.println("&&&&&&&&&&&&&&");
	}

}

class Landing implements AutoCloseable
{

	
	public void close() throws Exception {
		
		
		System.out.println("shud down the resourse");
		
	}
	
}
