package TreeMap;

import java.util.Comparator;
import java.util.TreeMap;

public class CompareSalaryUsingComparator {
	
	public static void main(String[] args)
	{
		TreeMap<Employee, String> tm = new TreeMap<Employee,String>(new Intdescending());
		
		tm.put(new Employee("parvin",30000),"IT");
	    tm.put(new Employee("Rohit",400000),"Corporate");
	    tm.put(new Employee("virat",500000),"Cricket");
	    
	    
	    System.out.println(tm);
		
		
	}

}

class Employee 
{
	String name;
	int salary;
	
	public Employee(String name,int salary)
	{
		super();
		this.name = name;
		this.salary = salary;
		
	}
	
	public String toString()
	{
		return "name:"+name+ ",Salary"+salary;
	}
}

class Intdescending implements Comparator<Employee>
{

	@Override
	public int compare(Employee o1, Employee o2) {
		return Integer.compare(o2.salary,o1.salary);
	}
	
	
}
