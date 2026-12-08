package Revision_one;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class getproperfieldsfromclass {
	
	public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException, SecurityException, InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException, NoSuchFieldException
	{
		
		Class<?> cls = Class.forName("Revision_one.SevenKingdoms");
		
		Constructor<?> cons = cls.getDeclaredConstructor(String.class,int.class);
		
		cons.trySetAccessible();
		
		Object obj = cons.newInstance("baalveer",12);
		
		
		Method m = cls.getDeclaredMethod("Battle", String.class);
		
		m.trySetAccessible();
		
		m.invoke(obj,"Winterfale");
		
		Field f = cls.getDeclaredField("name");
		
		f.trySetAccessible();
		
		System.out.println(f.get(obj));
		
		
		
		
	}

}

class SevenKingdoms
{
	private String name = "Ameond_targerion";
	int no;
	
	public SevenKingdoms(String i,int s)
	{
		
		System.out.println(i.length()+s);
	}
	
	public void Battle(String Kingdom)
	{
		System.out.println("I won every battle:"+Kingdom);
	}
}
