package Copying_TechniquesinJava;

public class Deepcopyone {
	
	public static void main(String[] args) throws CloneNotSupportedException
	{
		Leagues leag = new Leagues("ipl","cpl","bbl","county");
		
		Cricket cric = new Cricket(11,"mumbai_indians",leag);
		
		System.out.println(cric.team_name);
		
		Cricket cric2 = (Cricket)cric.clone();
		
		System.out.println(cric2.team_name);
		
		System.out.println(cric.leag.one);
		
		cric2.leag.one ="SMT";
		
		System.out.println(cric2.leag.one);
		System.out.println(cric.leag.one);
	}

}

class Cricket implements Cloneable
{
	int player;
    String team_name;
    Leagues leag;
	public Cricket(int player, String team_name, Leagues leag) {
		super();
		this.player = player;
		this.team_name = team_name;
		this.leag = leag;
	}
	
	public Object clone() throws CloneNotSupportedException
	{
		Cricket c3 = (Cricket) super.clone();
	    c3.leag = (Leagues)this.leag.clone();
	    return c3;
		
		//return super.clone();
	}
}

class Leagues implements Cloneable
{
	String one;
	String two;
	String three;
	String four;
	public Leagues(String one, String two, String three, String four) {
		super();
		this.one = one;
		this.two = two;
		this.three = three;
		this.four = four;
		
	}
	
	public Object clone() throws CloneNotSupportedException
	{
		return super.clone();
	}
	
}
