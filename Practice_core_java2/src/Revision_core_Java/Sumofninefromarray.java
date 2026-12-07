package Revision_core_Java;

public class Sumofninefromarray {
	
	public static void main(String[] args)
	{
		int[] array = {2,2,4,5,7,8,1,5,4,6,3,0};
		
		for(int i=0;i<array.length;i++)
		{
			for(int j=i+1;j<array.length;j++)
			{
				if(array[i]+array[j]==9)
				{
					System.out.println(array[i]+"+"+array[j]+"="+9);
				}
			}
		}
	}

}
