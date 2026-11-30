package Practice_with_java;

public class hashcodeandequalscontract {
	
	public static void main(String[] args)
	{
		Cityy c1 = new Cityy("pune");
		Cityy c2 = new Cityy("Beed");
		
		System.out.println(c1.hashCode());
		System.out.println(c2.hashCode());
		System.out.println(c1.equals(c2));
	}

}

class Cityy
{
	String name ;
	
	public Cityy(String name)
	{
		this.name = name;
	}
	public int hashCode()
	{
		return this.name.length();
	}
	
	public boolean equals(Object obj)
	{
		Cityy c3 = (Cityy)obj;
		
		return this.name.equals(c3.name);
	}
}
