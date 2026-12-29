package StreamApi_Practice;

public class Anonomusclassone {
	
	public static void main(String[] args)
	{
		I_Movie mov = new I_Movie() {
			
			public void makemovie()
			{
				System.out.println("RRR is made by ss.Rajamouly");
			}
			
			public int payment()
			{
				return 50000;
			}
		};
		
		mov.makemovie();
		int j=mov.payment();
		
		System.out.println(j);
	}

}

interface I_Movie
{
	 void makemovie();
	
	 int payment();
}
