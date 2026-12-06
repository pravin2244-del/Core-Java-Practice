package Revision_core_Java;

public class sumofseven {
	
	public static void main(String[] args)
	{
		int[] array = {2,3,4,5,2,0,7,6,1};
		
		// print i,j from i+j==7
		
		for(int i=0;i<array.length;i++)
		{
			for(int j=i+1;j<array.length;j++)
			{
				if(array[i]+array[j]==7)
				{
					System.out.println(array[i]+"+"+array[j]+"=="+7);
				}
			}
				
		}
	}

}
