package Revision_n;

import java.util.ArrayList;

public class checkcontainsMethod {
	
	public static void main(String[] args)
	{
		ArrayList<Movie> arr = new ArrayList<Movie>();
		
		arr.add(new Movie("pushpa",12333));
		
		arr.add(new Movie("Bhaymar",12332));
		
		System.out.println(arr);
		
		System.out.println(arr.contains(new Movie("pushpa",12333)));
		
		
		
	}

}

class Movie
{
	String name;
	int budget;
	
	public Movie(String name,int budget)
	{
		this.name = name;
		this.budget = budget;
	}
	
	public String toString()
	{
		return "name:"+name+",Budget:"+budget;
	}
	
	public boolean equals(Object obj)
	{
		Movie m = (Movie)obj;
		return this.name.equals(m.name)&&this.budget==m.budget;
	}
}
