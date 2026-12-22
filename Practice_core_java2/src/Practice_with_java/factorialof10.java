package Practice_with_java;

public class factorialof10 {
	
	public static void main(String[] args)
	{
		int num = 10;
		
		long fact = 1;
		
		for(int i=1;i<=num;i++)
		{
			fact = fact*i;
		}
		
		System.out.println("factorial:"+fact);
	}

}
