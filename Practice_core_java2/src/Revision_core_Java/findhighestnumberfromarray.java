package Revision_core_Java;

public class findhighestnumberfromarray {
	
	public static void main(String[] args)
	{
		int[] arr = {12,22,33,4,4,55,66,55};
		
		int num = -2147483648;
		
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]>num)
			{
				num = arr[i];
			}
		}
		
		System.out.println(num);
	}

}
