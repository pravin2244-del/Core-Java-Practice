package Practice_with_java;

public class makeseclastcharcapital {
	
	public static void main(String[] args)
	{
		String str = "hanuman";
		
		String result = str.substring(0,str.length()-2)+str.substring(str.length()-2).toUpperCase();
		
		System.out.println(result);
	}

}
