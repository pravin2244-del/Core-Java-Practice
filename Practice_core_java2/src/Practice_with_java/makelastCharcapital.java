package Practice_with_java;

public class makelastCharcapital {
	
	public static void main(String[] args)
	{
		String str = "earth";
		
		String result = str.substring(0,str.length()-1)+str.substring(str.length()-1).toUpperCase();
		
		System.out.println(result);
	}

}
