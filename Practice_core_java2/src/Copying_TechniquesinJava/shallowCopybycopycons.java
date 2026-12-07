package Copying_TechniquesinJava;

public class shallowCopybycopycons {
	
	public static void main(String[] args)
	{
		Famousplace famous = new Famousplace("Harbour_Bridge");
		
		City city = new City(1,"sydney","2322323",famous);
		
		City city2 = new City(city);
		
		System.out.println("city:"+city.name);
		
		System.out.println("city2:"+city2.name);
		
		System.out.println("===================================");
		
		city2.name = "malbourn";
		
        System.out.println("city:"+city.name);
		
		System.out.println("city2:"+city2.name);
		
		System.out.println("========================================");
		
		System.out.println("cityplace:"+city.fplace.placename);
		
		System.out.println("cityplacetwo:"+city2.fplace.placename);
		
		System.out.println("=========================================");
		
		city2.fplace.placename = "QueenVictoriaMArket";
		
        System.out.println("cityplace:"+city.fplace.placename);
		
		System.out.println("cityplacetwo:"+city2.fplace.placename);
		
		
		
		
	}

}

class City
{
	int rank;
	String name;
    String pincode;
    Famousplace fplace;
    
    public City(int rank, String name, String pincode,Famousplace fplace) 
    {
		this.rank = rank;
		this.name = name;
		this.pincode = pincode;
		this.fplace = fplace;
	}
    
    public City(City city)
    {
    	this.rank = city.rank;
    	this.name = city.name;
    	this.pincode = city.pincode;
    	this.fplace = city.fplace;
    }
	
    
}

class Famousplace
{
	String placename;
	
	public Famousplace(String placename)
	{
		this.placename = placename;
	}
	
	public Famousplace(Famousplace fp)
	{
		this.placename = fp.placename;
	}
}
