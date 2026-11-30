package Practice_with_java;

public class Hashcode {
	public static void main(String[] args)
	{
		King k = new King(45,"Rohit");
		
		King k2 = new King(45,"Rohit"); 
		
		System.out.println(k.hashCode());
		System.out.println(k2.hashCode());
	}
	

}

class King
{
	 
	int id;
	 String name;

	public King(int id,String name)
	{
		this.id = id;
		this.name = name;
	}
}
