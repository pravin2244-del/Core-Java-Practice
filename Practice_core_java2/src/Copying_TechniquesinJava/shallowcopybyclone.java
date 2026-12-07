package Copying_TechniquesinJava;

public class shallowcopybyclone {
	
	public static void main(String[] args) throws CloneNotSupportedException
	{
		Subject sub = new Subject("Maths","History","Science","English");
		
		Teachers teach = new Teachers(101,"Sagar sir","Betech",sub);
		
		System.out.println("Teacher:"+teach.name);
		
		Teachers teach2 = (Teachers)teach.clone();
		
		System.out.println("Teacher2:"+teach2.name);
		
		System.out.println("****************************************");
		
	    System.out.println("Teacher_sub2:"+teach.subject.sub2);
	    
	    System.out.println("Teacher2_sub2:"+teach2.subject.sub2);
	    
	    System.out.println("********************************************");
	    
	    System.out.println("changing the name of teacher2.....");
	    
	    teach2.name = "Dinesh sir";
	    
	    System.out.println("Teacher:"+teach.name);
	    
	    System.out.println("Teacher2:"+teach2.name);
	    
	    System.out.println("************************************");
	    
	    System.out.println("changing the techers2 cha sub2.....");
	    
	    teach.subject.sub2 = "Java";
	    System.out.println("Teacher_sub2:"+teach.subject.sub2);
	    
	    System.out.println("Teacher2_sub2:"+teach2.subject.sub2);
	    
	    
	    
		
	}

}

class Teachers implements Cloneable
{
	int id;
	String name;
	String degree;
	Subject subject;
	
	public Teachers(int id, String name, String degree,Subject subject) {
		
		this.id = id;
		this.name = name;
		this.degree = degree;
		this.subject = subject;
	}
	
	public Object clone() throws CloneNotSupportedException
	{
		return super.clone();
	}
	
}


class Subject
{
	String sub1;
	String sub2;
	String sub3;
	String sub4;
	
	public Subject(String sub1, String sub2, String sub3, String sub4) {
		
		this.sub1 = sub1;
		this.sub2 = sub2;
		this.sub3 = sub3;
		this.sub4 = sub4;
	}
	
}