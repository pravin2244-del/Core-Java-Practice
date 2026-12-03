package Copying_TechniquesinJava;

public class shallowcopyfour {
	
	public static void main(String[] args) throws CloneNotSupportedException
	{
		Actor act = new Actor("Rocking Yash","Imran hasmi","Rajpal","Ranveer kapoor","sanjay Dutt");
		
		Movie m = new Movie(1219,"Ramayan",act);
		
		System.out.println("m:"+m.name);
		System.out.println("m_lead:"+m.act.lead);
		System.out.println("==============================");
		
		//create the clone object of movie 
		
		Movie m2 = (Movie)m.clone();
		
		System.out.println("m2:"+m.name);
		
		System.out.println("m2_lead:"+m.act.lead);
		
		System.out.println("=============================");
		
		System.out.println("change the name of m.............");
		
		m.name = "Aadipurus";
		
		System.out.println("m:"+m.name);
		
		System.out.println("m2:"+m2.name);
		
		System.out.println("===========================");
		
		System.out.println("change the name of lead of m.............");
		
		m.act.lead = "Superstar Prabhas";
		
		System.out.println("show the magic.........");
		
		System.out.println("m_lead:"+m.act.lead);
		
		System.out.println("m2_lead:"+m2.act.lead);
		
		
	}

}
class Movie implements Cloneable
{
	int budget;
	String name;
	Actor act;
	public Movie(int budget, String name, Actor act) {
		super();
		this.budget = budget;
		this.name = name;
		this.act=act;
	}
	
	public Object clone() throws CloneNotSupportedException
	{
		return super.clone();
	}
	
}
class Actor
{
	String lead;
	String Romantic;
	String Comedian;
	String supporting;
	String villain;
	
	public Actor(String lead, String Romantic, String Comedian,String supporting, String villain)
	{
		super();
		this.lead = lead;
		this.Romantic = Romantic;
		this.Comedian = Comedian;
		this.supporting = supporting;
		this.villain = villain;
		
		
	}
	
}