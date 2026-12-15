package Revision_n;

public class primenumbersfrom1to100 {
	
	public static void main(String[] args)
	{
		int num = 100;
		int counter = 0;
		
		for(int i=1;i<=num;i++)
		{
			boolean flag = true;
			
			for(int j=2;j<i;j++)
			{
				if(i%j==0)
				{
					flag = false;
					break;
				}
			}
			
			if(flag == true)
			{
				System.out.println("PrimeNumber:"+i);
				counter++;
			}
		}
		
		System.out.println("count:"+counter);
	}

}
