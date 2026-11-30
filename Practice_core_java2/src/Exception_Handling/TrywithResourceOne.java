package Exception_Handling;

import java.io.Closeable;
import java.io.IOException;

public class TrywithResourceOne {
	
	public static void main(String[] args)
	{
		try(Mirchi mir = new Mirchi();)
		{
			System.out.println("lalaallalalal");
		}
		catch(IOException ex)
		{
			ex.printStackTrace();
		}
		System.out.println("@@@@@@@@@@@@");
	}

}

class Mirchi implements Closeable
{
	
    @Override
	public void close() throws IOException {
	System.out.println("Off the button:");
		
	}
}
