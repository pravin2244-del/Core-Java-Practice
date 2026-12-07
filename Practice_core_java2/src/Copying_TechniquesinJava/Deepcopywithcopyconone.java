package Copying_TechniquesinJava;

public class Deepcopywithcopyconone {
	
	public static void main(String[] args)
	{
		Team t = new Team("Mumbai_Indians");
		
		Player player = new Player("Rohit" ,"45",t);
		
		Player player2 = new Player(player);
		
		System.out.println(player.name);
		
		System.out.println(player2.name);
		
		System.out.println("=============================");
		
		player2.name = "King_Kohli";
		
		System.out.println("player:"+player.name);
		
		System.out.println("player2:"+player2.name);
		
		System.out.println("==================================");
		
		
		player2.team.teamname = "Royal chalanges benguluru";
		
		System.out.println("playerone:"+player.team.teamname);
		System.out.println("playertwo:"+player2.team.teamname);
	}

}

class Player
{
	String name;
	String number;
	Team team;
	
	public Player(String name, String number,Team team) {
		super();
		this.name = name;
		this.number = number;
		this.team = team;
	}
	
	public Player(Player player)
	{
		this.name = player.name;
		this.number = player.number;
		this.team = new Team(player.team);
	}
}

class Team
{
	String teamname;

	public Team(String teamname) {
		super();
		this.teamname = teamname;
	}
	
    public Team(Team t)
    {
    	this.teamname = t.teamname;
    }
	
}
