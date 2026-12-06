package Revision_core_Java;

public class reversedwithstar {
	
	public static void main(String[] args)
	{
		String str = "North remembers we know ko king";
		
	
		
		for(int i=str.length()-1;i>=0;i--)
		{
	
			if(str.charAt(i)=='a'  || str.charAt(i)=='e' || str.charAt(i)=='o' || str.charAt(i)=='i' || str.charAt(i)=='u')
			{
				System.out.print("*");
			}
			
			else
			{
				System.out.print(str.charAt(i));
			}
		}
		
		//System.out.println(str1);
	}

}
