package Polymorphism;

public class covariantreturntype {
	
	public static void main(String[] args)
	{
		Marval marval = new Avengers();
		
		marval.hitmovies();
	}

}

class Marval
{
	public Marval hitmovies()
	{
		System.out.println("marval always gives hit movies....");
		
		return new Marval();
	}
	
	public void HitMovie()
	{
		System.out.println("Every movie did not became hit .....");
	}
}

class Avengers extends Marval
{
	
	public Avengers hitmovies()
	{
		System.out.println("Avengers are always roar....");
		
		return new Avengers();
	}
}
