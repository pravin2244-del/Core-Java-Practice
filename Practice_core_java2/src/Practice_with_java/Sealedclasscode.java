package Practice_with_java;

public class Sealedclasscode {
	
	public static void main(String[] args)
	{
		Carss car = new Carss();
		
		car.CarInfo();
		car.drive();
		
		Bike33 bike = new Bike33();
		bike.drive();
	}

}

sealed class Vehicle permits Bike33 ,Carss
{
	public void drive()
	{
		System.out.println("drive slowly.............");
	}
}

final class Carss extends Vehicle
{
     public void CarInfo()
     {
    	 System.out.println("Every car buy after...........");
     }
}

final class Bike33 extends Vehicle
{
	public void BikeInfo()
	{
     System.out.println("Bike is very easy for ride.....");
	}
}



