package StreamApIOperations;

import java.util.List;

public class EmpSalaryfilter {
	public static void main(String[] args)
	{
		List<EmployeeSal> list = List.of(new EmployeeSal(101, 25000,"pravin"), 
				     new EmployeeSal(102, 35000,"Rahul"),new EmployeeSal(103, 45000,"Amit"),new EmployeeSal(104, 20000,"Sagar"));
		
		     list.stream()
		     .filter(i->i.salary>35000)
		     .forEach(i->{System.out.println(i);});
	}
	
}

class EmployeeSal
{
	int id;
	double salary;
	String name;
	
	public EmployeeSal(int id, double salary,String name)
	{
		this.id = id;
		this.salary = salary;
		this.name = name;
	}
	
	public String toString()
	{
		return "id:"+id+ ", Salary:"+salary+", name:" +name;
	}
}
