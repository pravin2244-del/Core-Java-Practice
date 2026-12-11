package Revision_n;

import java.util.HashSet;

public class Checksizeofset {
	
	public static void main(String[] args)
	{
		HashSet<Student> set = new HashSet<Student>();
		
		set.add(new Student(101,"Kartik"));
		set.add(new Student(101,"Kartik"));
		
		System.out.println(set);
		
		System.out.println(set.size());
	}

}

class Student
{
	int id;
	String name;
	
	public Student(int id,String name)
	{
		super();
		this.name = name;
		this.id = id;
	}
	
	public int hashCode()
	{
		System.out.println("@@@@@@@@@@@@@@2");
		return this.id+this.name.length();
	}
	
	public String toString()
	{
		return "Id:"+id+ " Name:"+name;
	}
	
	public boolean equals(Object obj)
	{
		System.out.println("****************");
		Student s = (Student)obj;
		return this.id==s.id && this.name.equals(s.name);
	}
}

