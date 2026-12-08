package Revision_one;

public class RaceCondition {
	
	public static void main(String[] args) throws InterruptedException
	{
		Student_1 stud = new Student_1();
		
		Thread_1 t1 = new Thread_1();
		
		Threadtwo t2 = new Threadtwo();
		
		t1.stud = stud;
		t2.stud = stud;
		
		t1.start();
		t2.start();
		
		t1.join();
		t2.join();
		
		System.out.println(stud.getId());
		
	}

}

class Student_1
{
	int id;
	
	public void IncreaseId()
	{
		this.id++;
	}
	
	public int getId()
	{
		return this.id;
	}
}

class Thread_1 extends Thread
{
	public Student_1 stud;
	public void run()
	{
		for(int i=1;i<50000;i++)
		{
			stud.IncreaseId();
		}
	}
}

class Threadtwo extends Thread
{
	public Student_1 stud;
	public void run()
	{
		for(int i=1;i<50000;i++)
		{
			stud.IncreaseId();
		}
	}
}
