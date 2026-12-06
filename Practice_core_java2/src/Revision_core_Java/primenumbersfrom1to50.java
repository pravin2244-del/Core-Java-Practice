package Revision_core_Java;

public class primenumbersfrom1to50 {
	
	public static void main(String[] args)
	{
		int num = 50;
		int counter = 0;
		for(int i=1;i<num;i++)
		{
			
			if(i==1)
			{
				continue;
			}
			boolean slave = true;
			
			for(int j=2;j<i;j++)
			{
				if(i%j==0)
				{
					slave = false;
					break;
				}
			}
			
			if(slave == true)
			{
				System.out.println("PrimeNumber:"+i);
				counter++;
			}
		}
		
		System.out.println("count:"+counter);
	}

}
