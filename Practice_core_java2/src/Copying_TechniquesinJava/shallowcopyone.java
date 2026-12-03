package Copying_TechniquesinJava;

public class shallowcopyone {
	
	public static void main(String[] args) throws CloneNotSupportedException
	{
		Cricketer cric = new Cricketer("Virat");
		
		System.out.println(cric.name);
		
		Cricketer cric2 = (Cricketer)cric.clone();
		
		System.out.println(cric2.name);
		
		cric2.name = "Rohit";
		
		System.out.println(cric2.name);
		
		
	}

}

class Cricketer implements Cloneable
{
	String name;
	
	public Cricketer(String name)
	{
		this.name = name;
		
	}
	
	public Object clone() throws CloneNotSupportedException
	{
		return super.clone();
	}
	
	
}