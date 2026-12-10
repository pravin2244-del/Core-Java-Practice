package MocQuestions;

public class ReversedCharinsideString {
	
	public static void main(String[] aargs)
	{
		String s = "I am the best";
		
		String[] str = s.split(" ");
		
		String result = "";
		
		for(int i=0;i<str.length;i++)
		{
		    String str_1 = str[i];
		    
		    String reverse = "";
		    
		    for(int j=str_1.length()-1;j>=0;j--)
		    {
		    	reverse = reverse + str_1.charAt(j);
		    }
		    
		    result = result+reverse+" ";
		}
		
		
		System.out.println(result);
	}

}
