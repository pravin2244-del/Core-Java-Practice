package Revision_core_Java;

public class diagonalmatrix {
	
	public static void main(String[] args)
	{
		
        int[][] arr = new int[3][3];
		
		arr[0][0]=10;
		arr[0][1]=0;
		arr[0][2]=0;
		
		arr[1][0]=0;
		arr[1][1]=0;
		arr[1][2]=0;
		
		arr[2][0]=0;
		arr[2][1]=0;
		arr[2][2]=30;
		
		System.out.println("Matrix:");
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr.length;j++)
			{
				System.out.print(arr[i][j]+ " ");
			}
			
			System.out.println();
		}
		
		boolean zerocheck = true;
		boolean nonzerocheck = true;
		
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr.length;j++)
			{
				if(i==j)
				{
					if(arr[i][j]==0)
					{
						zerocheck = false;
					}
				}
				else
				{
					if(arr[i][j]!=0)
					{
						nonzerocheck = false;
					}
				}
			}
		}
		
		if(zerocheck && nonzerocheck)
		{
			System.out.println("Diagonal Matrix:");
		}
		
		else
		{
			System.out.println("NON-Diagonal");
		}
		
	}

}
