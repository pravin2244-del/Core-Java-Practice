package Revision_core_Java;

public class reversedCharacterinsidethestrings {
	
	public static void main(String[] args)
	{
		String s = "Ramayna is the best movie";
		
		String[] str = s.split(" ");
		
		String result = " ";
		
		for(int i=0;i<str.length;i++)
		{
			String string = str[i];
		    String reverse = "";
			for(int j=string.length()-1;j>=0;j--)
			{
				reverse = reverse+string.charAt(j);
			}
			
			result = result +reverse+" ";
		}
		
		System.out.println(result);
	}

}
