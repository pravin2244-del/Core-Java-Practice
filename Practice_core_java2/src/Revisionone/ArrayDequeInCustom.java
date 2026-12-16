package Revisionone;

import java.util.ArrayDeque;

public class ArrayDequeInCustom {
	
	public static void main(String[] args)
	{
		ArrayDeque<Movies> AD = new ArrayDeque<Movies>();
		
		AD.add(new Movies(23000,"Ramayna"));
		AD.add(new Movies(33300,"Salar"));
		AD.add(new Movies(44444,"KGF"));
		AD.add(new Movies(22222,"Shiva"));
		
		System.out.println(AD);
		
		System.out.println(AD.offerFirst(new Movies(1212222,"Tumbad"))); //as ArrayDequeu
		
		System.out.println(AD);
		
		System.out.println(AD.offerLast(new Movies(201,"Gondhal")));//As a stack behavour
		
		System.out.println(AD);
		
		System.out.println(AD.peekFirst());//as a Dequeu
		
		System.out.println(AD.peekLast()); // as a stack
	}

}

class Movies
{
	double budget;
	String name;
	
	public Movies(double budget,String name)
	{
		this.budget = budget;
		this.name = name;
	}
	
	public String toString()
	{
		return "Budget:"+budget+ " Name:"+name;
	}
}
