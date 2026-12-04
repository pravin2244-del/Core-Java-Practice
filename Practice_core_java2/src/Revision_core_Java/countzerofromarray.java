package Revision_core_Java;

public class countzerofromarray {
	
	public static void main(String[] args)
	{
		int[] array = {0,2,3,1,9,7,0,0,2,0};
		
		int count=0 ;
		
		for(int i=0;i<array.length;i++)
		{
			if(array[i]==0)
			{
				count++;
			}
		}
		
		System.out.println("count:"+count);
	}

}
