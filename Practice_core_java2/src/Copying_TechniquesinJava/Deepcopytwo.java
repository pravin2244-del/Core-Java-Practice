package Copying_TechniquesinJava;

public class Deepcopytwo {
	
	public static void main(String[] args) throws CloneNotSupportedException
	{
		Empaddress add = new Empaddress("Pune","Katraj","411048","99999999999");
		
		Employee emp = new Employee(2323,"Mr.pawar",add);
		
		System.out.println("emp:"+emp.name);
		
		System.out.println("emp:"+emp.add.Area);
		
		Employee emp2 = (Employee) emp.clone();
		
		System.out.println("emp2:"+emp2.name);
		
		System.out.println("emp2:"+emp2.add.Area);
		
		System.out.println("===============================");
		
		System.out.println("change the name of emp2.......");

		emp2.name = "Mr.pravin anil Jadhav";
		
		System.out.println("emp2:"+emp2.name);
		
		System.out.println("emp:"+emp.name);
		
		System.out.println("==============================");
		
		System.out.println("change the Area of emp2........");
		
		emp2.add.Area = "Kharadi";
		
		System.out.println("emp2_area:"+emp2.add.Area);
		
		System.out.println("emp_area:"+emp.add.Area);
		
	}

}

class Employee implements Cloneable
{
	int id;
	String name;
	Empaddress add;
	public Employee(int id, String name, Empaddress add) {
		super();
		this.id = id;
		this.name = name;
		this.add = add;
	}
	
	public Object clone() throws CloneNotSupportedException
	{
		Employee emp3 =  (Employee) super.clone();
		emp3.add = (Empaddress )this.add.clone();
		
		return emp3;
	}
}

class Empaddress implements Cloneable
{
	String city;
	String Area;
	String pincode;
	String mobile;
	public Empaddress(String city, String area, String pincode, String mobile) {
		super();
		this.city = city;
		Area = area;
		this.pincode = pincode;
		this.mobile = mobile;
	}
	
	public Object clone() throws CloneNotSupportedException
	{
		return super.clone();
	}
}
