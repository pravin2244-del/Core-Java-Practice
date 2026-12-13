package Practice_with_java;

public class MakefirstthreecharinCapital {
	
	public static void main(String[] args)
	{
		String str = "pravinjadhav";
		
		String result = str.substring(0,3).toUpperCase()+str.substring(3);
		
		System.out.println("Updated String:"+result);
	}

}
