package Practice_with_java;

public class CountObjectsInOneClass {
	
	public static void main(String[] args)
	{
		Plane aero = new Plane();
		Plane aero1 = new Plane();
		Plane aero2 = new Plane();
		Plane aero3 = new Plane();
		
		
		
		System.out.println(Plane.counter);
		
	}
	
	

}

class Plane
{
	static  int counter =0;
	
	public Plane()
	{
		counter++;
	}
}
