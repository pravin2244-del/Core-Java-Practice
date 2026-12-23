package Practice_with_java;

public class copyconstructor {
	
	public static void main(String[] args)
	{
		Lerner lerner = new Lerner(101,"pravin");
		
		Lerner lerner2 = new Lerner(lerner);
		
		System.out.println("Original Object:");
        lerner.display();

        System.out.println("----------------");

        System.out.println("Copied Object:");
        lerner2.display();
	}

}

class Lerner
{
	int id;
	String name;
	public Lerner(int id,String name)
	{
		this.id =id;
		this.name = name;
	}
	
	public Lerner(Lerner lerner)
	{
		this.id = lerner.id;
		this.name = lerner.name;
	}
	
	void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }
}
