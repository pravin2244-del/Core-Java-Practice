package Revision_core_Java;

public class ReversedCharInsideString {
	
	public static void main(String[] args)
	{
		String str = "Pravin is the shravin:";
		
		String[] str1 = str.split(" ");
		
		String result = "";
		
		for(int i=0;i<str1.length;i++)
		{
		  
			String word = str1[i];
			String reverse = "";
		   for(int j=word.length()-1;j>=0;j--)
		    {
			    reverse = reverse+word.charAt(j);
		    }
		   
		   result = result + reverse + " ";
		}
		
		System.out.println(result);
	}

}
