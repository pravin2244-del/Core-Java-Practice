package Revision_core_Java;

public class abstractioninjava {
	
	public static void main(String[] args)
	{
		Movie m = new Actor();//polymorphic object
		
		m.budget = 10202;
		
		m.Movie_name = "Salar";
		
		System.out.println(m.budget);
		
		System.out.println(m.Movie_name);
		
		m.ShootMovie();
		m.action();
		
	}

}

abstract class Movie
{
	int budget;
	String Movie_name;
	
	abstract public void ShootMovie();
	
	abstract public void action();
	
}

class Actor extends Movie
{
	public void ShootMovie()
	{
		System.out.println("You can shoot any movie in within year");
	}
	
	public void action()
	{
		System.out.println("every action movie is going to be the hit");
	}
}
