package Revision_core_Java;

public class encapsulation {
	
	public static void main(String[] args)
	{
		School sc = new School();
		
		sc.setName("MIT");
		
		System.out.println(sc.getName());
		
		sc.setAddress("Kothrud,Pune");
		
		System.out.println(sc.getAddress());
	}

}

class School
{
	private String name ;
	
	private String address;
	
	public void exam()
	{
		System.out.println("exam are very important in are life:");
	}
	
	public void setName(String s)
	{
		if(s.length()>7)
		{
		this.name = s;
		}
	}
	
	public String getName()
	{
		return this.name;
	}
	
	public void setAddress(String s)
	{
		this.address = s;
		
	}
	
	public String getAddress()
	{
		return this.address;
	}
	
}
