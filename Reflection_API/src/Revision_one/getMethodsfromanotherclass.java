package Revision_one;

import java.lang.reflect.Method;

public class getMethodsfromanotherclass {
	
	public static void main(String[] args) throws ClassNotFoundException
	{
		Class<?> cls = Class.forName("Revision_one.Study");
		
		Method[] m = cls.getMethods();
		
		for(int i=0;i<m.length;i++)
		{
			System.out.println(m[i]);
		}
		
		System.out.println("===============================");
		
		System.out.println(m.length);
		
		System.out.println("===============================");
	}

}

class Study
{
	private void understand()
	{
		System.out.println("hum uttarv ke maharaj hain...");
	}
	
	public String reading()
	{
		return "Reflection_Api";
	}
	
	void writing()
	{
		System.out.println("Aogon targerion is the real king");
		
	}
	
}
