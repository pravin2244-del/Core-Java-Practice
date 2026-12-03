package Copying_TechniquesinJava;

public class Deepcopy {
	
	public static void main(String[] args) throws CloneNotSupportedException
	{
      Location loc = new Location("pune","Maharastra","411048","Singhgad_road","878776665555");
		
	  Fresher fres = new Fresher(101,"King_pravin",loc);
	  
	  System.out.println(fres.name);
	  
	  System.out.println(fres.loc.city);
	  
	  Fresher fres2 = (Fresher) fres.clone();
	   
	  System.out.println("fres2:"+fres2.name);
	  
	  System.out.println("======================================");
	  
	  System.out.println(fres.loc.pincode);
		
		System.out.println("================================");
		
		System.out.println("changing the name of stud2:");
		fres.name = "viraj";
		
		System.out.println("stud:"+fres.name);
		
		System.out.println("stud2:"+fres2.name);
		
		System.out.println("------------------------------");
		
		System.out.println("changing the pincode of stud2...");
		
		fres2.loc.pincode = "010100";
		
		System.out.println("stud2 pincode:"+fres2.loc.pincode);
		
		System.out.println("stud pincode:"+fres.loc.pincode);
	   
		
	}

}

class Fresher implements Cloneable
{
	int id;
	String name;
	Location loc;
	
	public Fresher(int id,String name,Location loc)
	{
		this.id = id;
		this.name = name;
		this.loc = loc;
	}
	
	public Object clone() throws CloneNotSupportedException
	{
	    Fresher fres3 = (Fresher)super.clone();
	    fres3.loc = (Location)this.loc.clone();
	    return fres3;
		//return super.clone();
	}
	
	
}

class Location implements Cloneable
{
	String city;
	String state;
	String pincode;
	String locality;
	String mobile;
	
	

	public Location(String city, String state, String pincode, String locality, String mobile) 
	  {
		super();
		this.city = city;
		this.state = state;
		this.pincode = pincode;
		this.locality = locality;
		this.mobile = mobile;
	 }
	
	public Object clone() throws CloneNotSupportedException
	{
		return super.clone();
	}
}

