package Practice_with_java;

public class swaptwonumbers {
	
	public static void main(String[] args)
	{
		int a=200;
		int b=300;
		
		a = a^b;
		b = a^b;
		a = a^b;
		
		System.out.println("swapping of two numbers............");
		System.out.println("a:"+a);
		
		System.out.println("b:"+b);
		
	}

}
