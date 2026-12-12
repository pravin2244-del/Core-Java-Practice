package Revision_n;

import java.util.Objects;

public class ConctractHashcodeAndequals {
	public static void main(String[] args)
	{
		Book book = new Book("java",200);
		
		Book book1 = new Book("java",200);
		
		//System.out.println(book.equals(book1));
		
		System.out.println(book.hashCode());
		
		System.out.println(book1.hashCode());
		
				
		
	}

}

class Book
{
	String name;
	int price;
	
	public Book(String name,int price)
	{
		super();
		this.name = name;
		this.price = price;
	}
	
	public int hashCode()
	{
		return Objects.hash(this.price,this.name);
	}
	
	public boolean equals(Object obj)
	{
		Book b =(Book)obj;
		return this.price==b.price && this.name.equals(b.name);
	}
}
