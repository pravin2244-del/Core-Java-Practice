package Revision_n;

public class EvenAndOddSumIsPrime {
	
	public static void main(String[] args)
	{
		int num = 150;
		int Oddsum =0;
		int EvenSum =0;
		// find Even sum
		for(int i=1;i<=num;i++)
		{
			if(i%2==0)
			{
				EvenSum = EvenSum+i;
				System.out.println("Even:"+i);
			}
		}
		System.out.println("**************");
		System.out.println("EvenSum:"+EvenSum);
		
		// check Evensum is prime or not
		
		boolean flag = true;
		
			for(int j=2;j<EvenSum;j++)
			{
				if(EvenSum%j==0)
				{
					flag = false;
				}
			}
		
		
		if(flag == true)
		{
			System.out.println("Even_sum is Prime");
			System.out.println("****************");
		}
		
		else
		{
			System.out.println("Even_sum is Composite");
			System.out.println("******************");
		}
		
		//find OddSum
		
		for(int i=0;i<=num;i++)
		{
			if(i%2!=0)
			{
				System.out.println("Odd:"+i);
				
				Oddsum = Oddsum+i;
			}
		}
		
		System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@");
		System.out.println("Oddsum:"+Oddsum);
		
		//check Oddsum is prime or not
		
		
		boolean slag = true;
		

			for(int j=2;j<Oddsum;j++)
			{
				if(Oddsum%j==0)
				{
					slag = false;
				}
			}
		
		
		if(slag == true)
		{
			System.out.println("Oddsum is prime");
		}
		
		else
		{
			System.out.println("Oddsum is composite");
		}
	}

}
