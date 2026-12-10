package MocQuestions;

public class findfirst50Primeno {
	
	public static void main(String[] args)
	{
		int num = 2;
		
		int counter =0;
		
		while(counter<50)
		{
			boolean flag = true;
			
			for(int i=2;i<num;i++)
			{
				if(num%i==0)
				{
					flag = false;
					break;
				}
			}
			
			if(flag == true)
			{
				System.out.println("PrimeNumber:"+num);
				counter++;
				
			}
			
			num++;
			
			
		}
		
		System.out.println("Count:"+counter);
	}

}
