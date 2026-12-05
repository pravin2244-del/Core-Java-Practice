package Revision_core_Java;

public class Identitymatrixone {
	
	public static void main(String[] args)
	{
		int[][] arr = new int[3][3];
		
		arr[0][0]=1;
		arr[0][1]=0;
		arr[0][2]=0;
		
		arr[1][0]=1;
		arr[1][1]=1;
		arr[1][2]=0;
		
		arr[2][0]=0;
		arr[2][1]=0;
		arr[2][2]=1;
		
		System.out.println("Matrix:");
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr.length;j++)
			{
				System.out.print(arr[i][j]+ " ");
			}
			
			System.out.println();
		}
		
		boolean onecheck = true;
		boolean zerocheck = true;
		
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr.length;j++)
			{
				if(i==j)
				{
					if(arr[i][j]!=1)
					{
						onecheck = false;
					}
				}
				else
				{
					if(arr[i][j]!=0)
						
					{
						zerocheck = false;
					}
				}
			}
		}
		
		if(onecheck && zerocheck)
		{
			System.out.println("Identity matrix");
		}
		
		else
		{
			System.out.println("Simple matrix");
		}
		
		
		
	}

}
