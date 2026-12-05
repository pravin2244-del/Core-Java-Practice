package Revision_core_Java;

public class greatestvalue {
	public static void main(String[] args)
	{
		int[] arr = {11,22,33,44,55,33,2,91};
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
