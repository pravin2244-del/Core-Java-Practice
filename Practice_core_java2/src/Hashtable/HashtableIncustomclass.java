package Hashtable;

import java.util.Hashtable;
import java.util.Objects;

public class HashtableIncustomclass {
	
	public static void main(String[] args)
	{
		Employee emp = new Employee("pravin",50000,"pune");
		
		Employee emp1 = new Employee("pravin",50000,"pune");
		
		Employee emp2 = new Employee("pranav",50000,"kolkata");
		
		Hashtable<Employee,String> table = new Hashtable<Employee,String>();
		
		table.put(emp, "java developer");
		table.put(emp2, "data anylatics");
		table.put(emp1,"python developer");
		
		System.out.println(table);
		
		//System.out.println(table.hashCode());
		
		System.out.println(emp.hashCode());
		
		System.out.println(emp1.hashCode());
		
		System.out.println(emp.equals(emp1));
		
	}

}

class Employee
{
	String name;
	int Salary;
	String address;
	
	public Employee(String name,int Salary,String address)
	{
		super();
		this.name = name;
		this.Salary = Salary;
		this.address = address;
		
	}
	
	public int hashCode()
	{
		return Objects.hash(name,Salary,address);
	}
	
	public boolean equals(Object obj)
	{
		Employee em = (Employee)obj;
		return this.name.equals(em.name);
	}
	
	public String toString()
	{
		return "name:"+name+ ",Salary:"+Salary+ ", address:"+address;
	}
	
}

