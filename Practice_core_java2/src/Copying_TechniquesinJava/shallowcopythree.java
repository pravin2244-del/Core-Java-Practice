package Copying_TechniquesinJava;

public class shallowcopythree {
	
	public static void main(String[] args) throws CloneNotSupportedException
	{
		Address add = new Address("pune","Maharastra","411048","Singhgad_road","878776665555");
		
		Students stud = new Students(101,"King_pravin",add);
		
		System.out.println("stud:"+stud.name);
		
		System.out.println("stud pincode:"+stud.add.pincode);
		
		Students stud2 = (Students) stud.clone();
		
		System.out.println("----------------------------------");
		
		
		System.out.println("stud2:"+stud2.name);
		
		System.out.println(stud.add.pincode);
		
		System.out.println("================================");
		
		System.out.println("changing the name of stud2:");
		stud.name = "viraj";
		
		System.out.println("stud:"+stud.name);
		
		System.out.println("stud2:"+stud2.name);
		
		System.out.println("------------------------------");
		
		System.out.println("changing the pincode of stud2...");
		
		stud2.add.pincode = "010100";
		
		System.out.println("stud2 pincode:"+stud2.add.pincode);
		
		System.out.println("stud pincode:"+stud.add.pincode);
		
		
		
		
	}

}

class Students implements Cloneable
{
	int id;
	String name;
	Address add;
	
	public Students(int id,String name,Address add)
	{
		this.id = id;
		this.name = name;
		this.add = add;
	}
	
	public Object clone() throws CloneNotSupportedException
	{
		return super.clone();
	}
	
	
}

class Address
{
	String city;
	String state;
	String pincode;
	String locality;
	String mobile;
	
	

	public Address(String city, String state, String pincode, String locality, String mobile) {
		super();
		this.city = city;
		this.state = state;
		this.pincode = pincode;
		this.locality = locality;
		this.mobile = mobile;
	}
}
