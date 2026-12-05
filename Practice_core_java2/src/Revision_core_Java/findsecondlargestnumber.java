package Revision_core_Java;

public class findsecondlargestnumber {
	
	public static void main(String[] args)
	{
		int[] array = {12,34,90,33,44,323,212,233};
		
		//int num = -2147483648;
		
		int largest = array[0];
		int secondlargest = array[0];
		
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
		}
		
		System.out.println(secondlargest);
	}

}
