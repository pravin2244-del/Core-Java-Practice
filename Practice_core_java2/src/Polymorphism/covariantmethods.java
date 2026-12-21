package Polymorphism;

public class covariantmethods {
	
	public static void main(String[] args)
	{
		I_Movie mov = new Doomsday();
		
		mov.bigmovie();
		
		System.out.println("===============================");
		
		mov.bigbudget();
	}

}

interface I_Movie
{
	
	 I_Movie bigmovie();
	 
	 void bigbudget();
	 
}

class Doomsday implements I_Movie
{
	public Doomsday bigmovie()
	{
		System.out.println("Doomsday are the biggest ever movie of marval.... ");
		return new Doomsday();
	}
	
	public void bigbudget()
	{
		System.out.println("Doomsday are the big budget movie of ever...");
	}
}
