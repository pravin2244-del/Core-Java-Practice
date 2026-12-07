package Copying_TechniquesinJava;

public class DeepcopywithCopyconsthree {
	
	public static void main(String[] args)
	{
		States state = new States("Rio_de_Janeiro");
		Country country = new Country(10,"Brzil","Football",state);
		
		Country country2 = new Country(country);
		
		System.out.println("country:"+country.name);
		
		System.out.println("country2:"+country2.name);
		
		System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@");
		
		System.out.println("country:"+country.sport);
		
		System.out.println("country2:"+country2.sport);
		
		System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@");
		
		System.out.println("countrystate:"+country.state.statename);
		
		System.out.println("country2state:"+country2.state.statename);
		
		System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@");
		
		country2.name = "Australia";
		
        System.out.println("country:"+country.name);
		
		System.out.println("country2:"+country2.name);
		
		System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@");
		
		
		country2.sport = "*Cricket*";
		
	    System.out.println("country:"+country.sport);
		
		System.out.println("country2:"+country2.sport);
		
		System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@");
		
		country2.state.statename = "Queensland";
		
        System.out.println("countrystate:"+country.state.statename);
		
		System.out.println("country2state:"+country2.state.statename);
		
		
		
		
		
		
	}

}

class Country
{
	int rank;
	String name;
	String sport;
	States state;
	
	public Country(int rank, String name, String sport,States state) 
	{
		this.rank = rank;
		this.name = name;
		this.sport = sport;
		this.state = state;
	}
	
	public Country(Country country)
	{
		this.rank = country.rank;
		this.name = country.name;
		this.sport = country.sport;
		this.state = new States(country.state);
	}
}

class States
{
	String statename;

	public States(String statename) {
	
		this.statename = statename;
	}
	
	public States(States st)
	{
		this.statename = st.statename;
	}

}
