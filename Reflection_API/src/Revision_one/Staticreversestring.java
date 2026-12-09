package Revision_one;

import java.lang.reflect.Field;

public class Staticreversestring {
	
	public static void main(String[] args) throws ClassNotFoundException, NoSuchFieldException, SecurityException, IllegalArgumentException, IllegalAccessException
	{
		Class<?> cls = Class.forName("Revision_one.Rain");
		
		Field f = cls.getDeclaredField("Type");
		
		f.setAccessible(true);
		
		System.out.println(f.get(null));
		
		String str = (String)f.get(null);
		
		if(str.length()>5)
		{
		
		String reversed = new StringBuilder(str).reverse().toString();
		
		System.out.println(reversed);
		}
		
		else
		{
			System.out.println(str);
		}
		
		
	}

}

class Rain
{
	private static String Type = "Drizzling";
	
}
