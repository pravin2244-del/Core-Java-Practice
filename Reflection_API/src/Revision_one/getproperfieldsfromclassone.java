package Revision_one;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class getproperfieldsfromclassone {
	
	public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException, SecurityException, InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException, NoSuchFieldException
	{
		Class<?> cls = Class.forName("Revision_one.Cricket");
		
		Constructor<?> cons = cls.getDeclaredConstructor(int.class,String.class);
		
		cons.trySetAccessible();
		
		Object obj = cons.newInstance(82,"King_Kohali");
		
		
		Method m = cls.getDeclaredMethod("century",String.class);
		
		m.trySetAccessible();
		
		m.invoke(obj,"oneday");
		
		
		Field f = cls.getDeclaredField("format");	
		
		f.trySetAccessible();
		
		System.out.println(f.get(obj));
		
		f.set(obj,"Test");
		
		System.out.println(f.get(obj));
		
		
	}

}

class Cricket
{
	private String format = "OneDayInternationals";
	
	public void century(String format)
	{
		System.out.println("Virat kohali hits a 52 centuris:"+format);
	}
	
	private Cricket(int n,String s)
	{
		System.out.println("********************");
		System.out.println(n+s.length());
		System.out.println("======================");
	}
	
}
