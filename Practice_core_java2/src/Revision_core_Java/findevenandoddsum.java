package Revision_core_Java;

public class findevenandoddsum {
	
	public static void main(String[] args)
	{
		int num = 50;
		
		int Evensum = 0;
		int Oddsum =0;
		
		//Find even number sum from 1 to 50
		
		for(int i=1;i<=num;i++)
		{
			if(i%2==0)
			{
				Evensum = Evensum+i;
			}
		}
		
		System.out.println("Evensum:"+Evensum);
		
		//check Evensum is prime or not
		boolean flag = true;
		for(int i=2;i<Evensum;i++)
		{
			
			if(Evensum%i==0)
			{
				flag = false;
				break;
			}
		}
		if(flag == true)
		{
			System.out.println("Evensum is prime:");
		}
		else
		{
			System.out.println("Evensum is compopsite:");
		}
		
		
		//find oddnumbersum
		
		for(int i=1;i<=num;i++)
		{
			if(i%2!=0)
			{
				Oddsum = Oddsum+i;
			}
		}
		
		System.out.println("Oddsum:"+Oddsum);
		boolean slave = true;
		for(int i=2;i<Oddsum;i++)
		{
			if(Oddsum%i==0)
			{
				slave = false;
			}
		}
		
		if(slave==true)
		{
			System.out.println("Oddsum is prime");
		}
		
		else
		{
			System.out.println("Oddsum is composite:");
		}
	}

}
