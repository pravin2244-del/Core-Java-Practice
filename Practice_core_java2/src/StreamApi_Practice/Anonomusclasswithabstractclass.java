package StreamApi_Practice;

public class Anonomusclasswithabstractclass {
	
	public static void main(String[] args)
	{
		Robotics robot = new Robotics() {
			
			public void machinelearning()
			{
				System.out.println("i learn the machine learning...");
			}
			
			public void datascience()
			{
				System.out.println("data science is the data science...");
			}
		};
		
		robot.datascience();
		
	}

}

abstract class Robotics
{
	abstract public void machinelearning();
	
	abstract public void datascience();
	
}
