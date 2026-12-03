package Copying_TechniquesinJava;

public class shallowcopy {
	public static void main(String[] args) throws CloneNotSupportedException
	{
		Actress act = new Actress("Madhuri");
		
		Actress act2 = (Actress)act.clone();
		
		System.out.println(act.name);
		
		System.out.println(act2.name);
		
		act2.name = "Katrina";
		
		System.out.println(act2.name);
		
		System.out.println(act.name);
	}

}

class Actress implements Cloneable
{
	String name;
	
	public Actress(String name)
	{
		System.out.println("***************");
		this.name = name;
	}
	
	public Object clone() throws CloneNotSupportedException
	{
		return super.clone();
	}
}
