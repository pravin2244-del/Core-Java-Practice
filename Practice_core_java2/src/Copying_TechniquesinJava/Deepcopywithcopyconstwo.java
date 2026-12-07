package Copying_TechniquesinJava;

public class Deepcopywithcopyconstwo {
	
	public static void main(String[] args)
	{
		Theatere t = new Theatere("Vasant_tokies");
		
		Cinema cinema = new Cinema(111,"Robot","rajniKant",t);
		
		Cinema cinema2 = new Cinema(cinema);
		
		System.out.println("cinema:"+cinema.name);
		
		System.out.println("cinema2:"+cinema2.name);
		
		cinema.name = "Robot2";
		System.out.println("=====================================");
		
        System.out.println("cinema:"+cinema.name);
		
		System.out.println("cinema2:"+cinema2.name);
		
		System.out.println("===================================");
		
		System.out.println("cinema:"+cinema.th.theatorname);
		
		System.out.println("cinema:"+cinema2.th.theatorname);
		
		System.out.println("==================================");
		
		cinema2.th.theatorname ="Alka talkies";
		
        System.out.println("cinema:"+cinema.th.theatorname);
		
		System.out.println("cinema:"+cinema2.th.theatorname);
		
		
		
		
		
		
	}

}

class Cinema
{
	double budget;
	String name;
	String lead_actor;
	Theatere th;
	
	
	public Cinema(double budget, String name, String lead_actor,Theatere th) {
		
		this.budget = budget;
		this.name = name;
		this.lead_actor = lead_actor;
		this.th = th;
	}
	
	public Cinema(Cinema cinema)
	{
		this.budget = cinema.budget;
		this.name = cinema.name;
		this.lead_actor = cinema.lead_actor;
		this.th = new Theatere(cinema.th);
	}
	
	
	
}


class Theatere
{
	String theatorname;

	public Theatere(String theatorname) {
		
		this.theatorname = theatorname;
	}
	
	public Theatere(Theatere t)
	{
		this.theatorname = t.theatorname;
	}
}
