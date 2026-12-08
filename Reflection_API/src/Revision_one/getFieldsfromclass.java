package Revision_one;

import java.lang.reflect.Field;

public class getFieldsfromclass {
	
	public static void main(String[] args) throws ClassNotFoundException
	{
		Class<?> cls = Class.forName("Revision_one.Cricketor");
		
		Field[] field = cls.getDeclaredFields();
		
		for(int i=0;i<field.length;i++)
		{
			System.out.println(field[i]);
		}
		
		System.out.println(field.length);
				
	}

}

class Cricketor
{
	int age;
	private String name;
	private int Runs;
}
