package Copying_TechniquesinJava;

public class DeepcopywithcopyConstructor {
	
	public static void main(String[] args)
	{
		Department d1 = new Department("HR");
		
		Employees emp = new Employees(101,"Mr.jadhav",50050,d1);
		
		Employees emp2 = new Employees(emp);
		
		System.out.println("emp:"+emp.name);
		
		System.out.println("emp2:"+emp2.name);
		
		System.out.println("=====================================");
		
		emp2.name = "Mr.kale";
		
        System.out.println("emp:"+emp.name);
		
		System.out.println("emp2:"+emp2.name);
		
		System.out.println("emp:"+emp.dept.dept);
		
		System.out.println("emp2:"+emp2.dept.dept);
		
		System.out.println("=================================");
		
		emp2.dept.dept = "IT";
		
		System.out.println(emp.dept.dept);
		
		System.out.println(emp2.dept.dept);
		
		System.out.println("============================");
		
		emp.dept.dept = "Cricket";
		
		System.out.println(emp.dept.dept);
		
		System.out.println(emp2.dept.dept);
		
		
		
	}

}

class Employees
{
	int id;
	String name;
	double salary;
	Department dept;

	
	public Employees(int id,String name,double salary,Department dept)
	{
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.dept = dept;
	}
	
	public Employees(Employees one)
	{
		this.id = one.id;
		this.name = one.name;
		this.salary = one.salary;
		this.dept =  new Department(one.dept);
	}
}

class Department
{
	String dept;
	
	public Department(String dept)
	{
		this.dept = dept;
	}
	
	public Department(Department department)
	{
		this.dept = department.dept;
	}
}
