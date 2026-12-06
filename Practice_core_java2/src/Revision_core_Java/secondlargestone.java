package Revision_core_Java;

public class secondlargestone {
	
	public static void main(String[] args)
	{
		int[] array = {12,22,44,264,973,183};
		
		int largest = array[0];
		int secondlargest = array[0];
	    int thirdlargest = array[0];
	   
		
		for(int i=0;i<array.length;i++)
		{
			if(array[i]>largest)
			{
				secondlargest = largest;
				largest = array[i];
			}
			
			else if(array[i]>secondlargest)
			{
				secondlargest = array[i];
			}
			
			else if(array[i]>thirdlargest)
			{
				thirdlargest = array[i];
			}
			
			
		}
			
		
		System.out.println(secondlargest);
		
		System.out.println(thirdlargest);
		
	
		
		
	}

}
