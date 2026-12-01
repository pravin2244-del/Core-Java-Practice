package Multithreading_In_Java;

import java.util.ArrayList;
import java.util.Objects;

public class AddRemoveInMutualsynwithcustom {
	
	public static void main(String[] args) throws InterruptedException
	{
		EmployeeManagement tcs = new EmployeeManagement();
		
		tcs.addRemove();
	}

}

class Employee_one
{
	int id;
	String name;
	String email;
	
	public Employee_one(int id,String name,String email)
	{
		super();
		this.id=id;
		this.name = name;
		this.email = email;
		
	}
	
	public String toString()
	{
		return "Id"+id+ " Name"+name+ " Email"+email;
	}
	
	public int hashCode()
	{
		return Objects.hash(email,id,name);
	}
	
	public boolean equals(Object obj)
	{
		Employee_one e = (Employee_one)obj;
		
		return this.id==e.id && this.name.equals(e.name) &&  this.email.equals(e.email); 
	}
	
	public void setid(int id)
	{
		this.id = id;
	}
	
	public int getid()
	{
		return this.id;
	}
	
	public void setName(String name)
	{
		this.name = name;
	}
	
	public String getName()
	{
		return this.name;
	}
	
	public void setemail(String email)
	{
		this.email = email;
	}
	
	public String getemail()
	{
		return this.email;
	}
}

class EmployeeManagement
{
	ArrayList<Employee_one> arr = new ArrayList<Employee_one>();
	
	public void addRemove() throws InterruptedException
	{
		int counter =0;
		
		while(true)
		{
			Employee_one emp = new Employee_one(counter,"abc","abc@gmail.com");
			
			if(arr.size()<10)
			{
				System.out.println("adding the element:");
				Thread.sleep(3000);
				arr.add(emp);
				counter++;
			}
			else
			{
				Thread.sleep(2000);
				
				System.out.println("size is greater than 10, so removing the elements::");
				
				Employee_one emp2 = arr.remove(0);
				System.out.println("removed employee:"+emp.getid());
			}
		}
	}
}
