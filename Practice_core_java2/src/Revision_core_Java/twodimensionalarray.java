package Revision_core_Java;

public class twodimensionalarray {
	
	public static void main(String[] args)
	{
		int [][] array = new int[3][3];
		
		array[0][0] = 1;
		array[0][1] = 0;
		array[0][2] = 0;
		
		array[1][0] = 0;
		array[1][1] = 1;
		array[1][2] = 0;
		
		array[2][0] = 1;
		array[2][1] = 0;
		array[2][2] = 1;
		
		System.out.println("Matrix:");
		for(int i=0;i<array.length;i++)
		{
			for(int j=0;j<array.length;j++)
			{
				System.out.print(array[i][j]+" ");
			}
			
			System.out.println();
		}
	}

}
