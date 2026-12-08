package Revision_one;

import java.lang.reflect.Method;

    // Reflection API

public class findmethodsfromclass {
	
	public static void main(String[] args) throws ClassNotFoundException
	{
		Class<?> cls = Class.forName("Revision_one.Student");
		
		Method[] method = cls.getMethods();
		
		for(int i=0;i<method.length;i++)
		{
		   System.out.println(method[i]);
		}
		
		System.out.println("*******************");
		
		System.out.println(method.length);
	}

}

class Student
{
	public void study()
	{
		System.out.println("I studed everyday....");
	}
	
	private int presenty()
	{
		return 0;
		
	}
	
	public String learning()
	{
		return "slow";
	}
}
