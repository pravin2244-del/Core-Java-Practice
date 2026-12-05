package Revision_core_Java;

public class first22Primenumbers {
	
	public static void main(String[] args)
	{
		int num = 2;
		int counter = 0;
		
		while(counter<22)
		{
			boolean slave = true;
			
			for(int i=2;i<num;i++)
			{
				if(num%i==0)
				{
					slave = false;
				}
			}
			
			if(slave == true)
			{
				System.out.println("PrimeNumber:"+num);
				counter++;
			}
			num++;
		}
	}

}
