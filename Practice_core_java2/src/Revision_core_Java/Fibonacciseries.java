package Revision_core_Java;

public class Fibonacciseries {
	
	public static void main(String[] args)
	{
		int num = 20;
		int first = 0;
		int second =1;
		
		System.out.println("Fibonnacci series:");
		for(int i=1;i<num;i++)
		{
			System.out.println(first+" ");
			int temp = first+second;
			
			first = second;
			second = temp;
			
		}
	}

}
