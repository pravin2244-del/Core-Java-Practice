package Copying_TechniquesinJava;

public class shallowcopytwo {
	
	public static void main(String[] args) throws CloneNotSupportedException
	{
		Book b = new Book(123,"History");
		
		System.out.println(b.name);
		
		Book b2 = (Book)b.clone();
		
		System.out.println("=====@@@Before b2 value change@@@=====");
		
		System.out.println(b2);
		
		b2.price = 264;
		
		b2.name = "Geography";
		
		System.out.println("====@@@After b2 value change@@@====");
		
		System.out.println(b2);
		
		System.out.println("======*****Print original object which is b****====");
		
		System.out.println(b);
		
	
	}

}
class Book implements Cloneable
{
	int price;
	String name;
	
	public Book(int price, String name)
	{
		this.price=price;
		this.name =name;
	}
	
	public Object clone() throws CloneNotSupportedException
	{
		return super.clone();
	}
	
	public String toString()
	{
		return "Price:"+price+ " name:"+name;
	}
}