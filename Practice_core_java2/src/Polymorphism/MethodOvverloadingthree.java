package Polymorphism;

public class MethodOvverloadingthree {
	public static void main(String[] args)
	{
		
		Throne the = new Throne();
		the.Housestark("nithesh");
		
	}

}

class Throne
{
	
	public void Housestark()
	{
		System.out.println("Robb stark is the first child of starks");
	}
	
	public void Housestark(String i)
	{
		System.out.println("John snow is the first child of starks:");
	}
	
}
