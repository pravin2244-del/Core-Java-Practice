package Revision_one;

import java.lang.reflect.Constructor;

public class getConstructorsfromclass {
	
	public static void main(String[] args) throws ClassNotFoundException
	{
		Class<?> cls = Class.forName("Revision_one.King");
		
		Constructor<?>[] cons = cls.getDeclaredConstructors();
		
		for(int i=0;i<cons.length;i++)
		{
			System.out.println(cons[i]);
		}
		System.out.println("==================");
		System.out.println(cons.length);
		System.out.println("=*=*=*=*=*=*=*=*=*=*");
	}

}

class King
{
	
	private King()
	{
		
	}
	
	public King(String name,int age)
	{
		
	}
	
	private King(String name)
	{
		
	}
}
