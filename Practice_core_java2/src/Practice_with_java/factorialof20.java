package Practice_with_java;

public class factorialof20 {
	
	public static void main(String[] args)
	{
		int num =20;
		
		long fact = 1;
		
		for(int i=1;i<=num;i++)
		{
			fact = fact*i;
		}
		
		System.out.println("factorial:"+fact);
	}

}
