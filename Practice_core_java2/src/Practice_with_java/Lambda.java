package Practice_with_java;

public class Lambda {
	
	public static void main(String[] args)
	{
		I_Empire emp = ()->{System.out.println("Ture Emporer alway ready for war");
	
		};
		emp.war();
	}

}

interface I_Empire
{
	void war();
	//void battle();
	
}
