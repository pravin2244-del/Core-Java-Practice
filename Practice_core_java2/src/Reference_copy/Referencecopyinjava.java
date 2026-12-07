package Reference_copy;

public class Referencecopyinjava {
	
	public static void main(String[] args)
	{
		Student stud = new Student(45,"Pravin");
		
		System.out.println("studname:"+stud.name);
		
		Student stud2 = stud;
		
		System.out.println("stud2name:"+stud2.name);
		
		System.out.println("=================================");
		
		System.out.println("Changing the name of stud2........");
		
		stud2.name = "Rohit";
		
		System.out.println("stud2name:"+stud2.name);
		
		System.out.println("studname:"+stud.name);
	}

}

class Student
{
	int id;
	String name;
	
	public Student(int id,String name)
	{
		this.id = id;
		this.name = name;
	}
}
