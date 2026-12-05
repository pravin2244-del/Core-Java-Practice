package Revision_core_Java;

public class findsecondlowestnumber {
	
	public static void main(String[] args)
	{
		int[] arr = {12,34,55,87,666,55,4,33};
		
		//int num = 2147483647;
		
		int lowest = arr[0];
		
		int secondlowest = arr[0];
		
	
		for(int i=0;i<arr.length;i++)
		{
			if(lowest>arr[i])
			{
				secondlowest = lowest;
				lowest = arr[i];
			}
			
			else if(secondlowest>arr[i])
			{
				secondlowest = arr[i];
		    }
			
			
				        
		}
		
		System.out.println("Lowest:"+lowest);
		
		System.out.println("SecondLowest:"+secondlowest);
		
		
		
	}

}
