package Polymorphism;

public class MethodOverridingsix {
	
	public static void main(String[] args)
	{
		Jdk one = new Jdk();
		one.running();
		
	}

}

class Jdk
{
	 void running()
	{
		System.out.println("Jdk helps to run java program");
		
	}
}

class Jvm extends Jdk
{
	 void running(int n)
	{
		System.out.println("Jvm run to java program ");
	}
	
	void running()
	{
		System.out.println("Jvm is the java virtual machine");
	}
	
	protected void running(String s ,int l)
	{
		System.out.println("Jvm runs code line by line");
	}
	
	public void running(String n)
	{
		System.out.println("jvm runs java program from top to bottom");
		
	}
}
