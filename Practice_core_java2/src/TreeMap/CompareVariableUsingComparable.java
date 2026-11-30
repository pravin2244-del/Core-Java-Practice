package TreeMap;

import java.util.TreeMap;

public class CompareVariableUsingComparable {
	
	public static void main(String[] args)
	{
		TreeMap<Student, String> TM = new TreeMap<Student,String>();
		
		TM.put(new Student("parvin",99.9),"Pass");
		TM.put(new Student("Rohan",88.8), "Pass");
		TM.put(new Student("Sohel",33.3), "fail");
		
		System.out.println(TM);
	}

}

class Student implements Comparable<Student>
{
	String name;
	double percentage;
	
	public Student(String name,double percentage)
	{
		super();
		this.name = name;
		this.percentage = percentage;
	}

	@Override
	public int compareTo(Student o) {
		
		return Double.compare(this.percentage,o.percentage);
	}
	
	public String toString()
	{
		return "name:"+name+ ",percentage"+percentage;
	}
	
	
}
