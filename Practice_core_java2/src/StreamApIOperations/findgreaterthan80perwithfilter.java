package StreamApIOperations;

import java.util.List;

public class findgreaterthan80perwithfilter {
	
	public static void main(String[] args)
	{
		List<Percentage> students = List.of(new Percentage(11,"raj",80.0),
				
				new Percentage(22,"tine",85.00),new Percentage(33,"sakshi",90.00),
				new Percentage(44,"Alisha",95.00),new Percentage(55,"Suresh",75));
		
		students.stream()
		       .filter(i->i.percentage==90)
		        //.filter(i->i.name.startsWith("A"))
		        .forEach(i->{System.out.println(i);});
	}

}

class Percentage
{
	int roll;
	String name;
	double percentage;
	
	public Percentage(int roll,String name,double percentage)
	{
		this.roll = roll;
		this.name = name;
		this.percentage  = percentage;
	}
	
	public String toString()
	{
		return "Roll:"+roll+ ",name:"+name+ ",percent:"+percentage;
	}
}
