package Revision_core_Java;

public class encapsulationone {
	
	public static void main(String[] args)
	{
		Instagram Ins = new Instagram();
		
		Ins.id = 2021;
		
		System.out.println(Ins.id);
		
		Ins.setPassword("its_ro_45");
		
		System.out.println(Ins.getPassword());
	}

}

class Instagram
{
	int id;
	private String Password;
	
	public void setPassword(String s)
	{
		this.Password = s;
	}
	
	public String getPassword()
	{
		return this.Password;
	}
}
