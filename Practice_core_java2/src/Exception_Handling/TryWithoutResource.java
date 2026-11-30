package Exception_Handling;
/**import java.io.Closeable;
import java.util.Scanner;*/
public class TryWithoutResource {
	
	public static void main(String[] args)
	{
		Surma sur = new Surma();
		try
		{
			//sur.close();
			System.out.println("*****");
			sur.close();
		}
		
		catch(Exception ex)
		{
			//System.out.println("^^^^^^^^");
			
		}
		
		System.out.println("^^^^^^^^");
		
	}

}

class Surma implements AutoCloseable 
{
	public void close() throws Exception
	{
		System.out.println("shut off the resource");
	}
}
