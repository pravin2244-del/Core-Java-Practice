package Practice_with_java;

public class Justmakefirstlettercapital {
	
	public static void main(String[] args)
	{
		String str = "average";
		
		String result = str.substring(0,1).toUpperCase()+str.substring(1);
		
		System.out.println(result);
	}

}
