package StreamApi_Practice;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupingByMethodIncustom {
	
	public static void main(String[] args)
	{
		List<Kamgar> Employee = List.of(new Kamgar(101,"Pravin","JavaDeveloper"),
				new  Kamgar(102,"Rohan","reactdeveloper"),
				new  Kamgar(103,"Gaytri","JavaDeveloper"),
				new  Kamgar(104,"Swati","reactdeveloper"),
				new  Kamgar(105,"Priyanka","JavaDeveloper"),
				new  Kamgar(106,"pranali","reactdeveloper"));
		
		System.out.println(Employee);
		
		Map<String,List<Kamgar>> mp = Employee.stream()
		        .collect(Collectors.groupingBy((i)->{return i.Role;}));
		        
		        System.out.println(mp);
				
	}

}

class Kamgar
{
	int emp_id;
	String name;
	String Role;
	
	public Kamgar(int emp_id,String name,String Role)
	{
		super();
		this.emp_id = emp_id;
		this.name = name;
		this.Role = Role;
	}

	
	public String toString() {
		return "Kamgar [emp_id=" + emp_id + ", name=" + name + ", Role=" + Role + "]";
	}
}
