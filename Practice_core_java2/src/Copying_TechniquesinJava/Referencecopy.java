package Copying_TechniquesinJava;

public class Referencecopy {
	
	public static void main(String[] args)
	{
		Student stud = new Student(101,89.99,"pravin");
		
		System.out.println(stud.name);
		System.out.println(stud);
		System.out.println(stud.percentage);
		
		Student stud2 = stud;
		
		stud2.name = "Kartik";
		
		stud2.percentage = 99.9;
		
		System.out.println(stud2);
		
	    System.out.println(stud2.name);
	}

}

class Student
{
	int id;
	double percentage;
	String name;
	
	public Student(int id,double percentage,String name)
	{
	   this.id = id;
	   this.percentage = percentage;
	   this.name = name;
	   
	}
	
	public String toString()
	{
		return "Id:"+id+ " name:"+name+ " Per:"+percentage;
	}
}
