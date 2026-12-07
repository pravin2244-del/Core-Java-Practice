package Copying_TechniquesinJava;

public class deepcopybyclone {
	
	public static void main(String[] args) throws CloneNotSupportedException
	{
		Weapon weapon = new Weapon("Sword","Axe","Shield","Hammer");
		
		Warrior warrior = new Warrior(12,"Daemon_targerion","Targerion",weapon);
		
		System.out.println("warrior:"+warrior.name);
		
		Warrior warrior2 = (Warrior) warrior.clone();
		
		System.out.println("warrior2:"+warrior2.name);
		
		System.out.println("=====================================");
		
		System.out.println("change the name of warrior2.....");
		
		warrior2.name = "Aemond_targerion";
		
		System.out.println("warrior:"+warrior.name);
		
		System.out.println("warrior2:"+warrior2.name);
		
		System.out.println("===============================");
		
		System.out.println("Deamons_weapon:"+warrior.weapon.type_one);
		
		System.out.println("Aemonds_weapon:"+warrior2.weapon.type_one);
		
		System.out.println("============================================");
		
		System.out.println("shit its biggest misatke aemond is master in Bow and arrow...");
		
		warrior2.weapon.type_one = "Bow_and_Arrow";
		
        System.out.println("Deamons_weapon:"+warrior.weapon.type_one);
		
		System.out.println("Aemonds_weapon:"+warrior2.weapon.type_one);
		
		
		
		
		
		
		
	}

}

class Warrior implements Cloneable
{
	int win;
	String name;
	String empire;
	Weapon weapon;
	
	public Warrior(int win, String name, String empire,Weapon weapon) {
	
		this.win = win;
		this.name = name;
		this.empire = empire;
		this.weapon = weapon;
	}
	
	public Object clone() throws CloneNotSupportedException
	{
		Warrior warrior3 =  (Warrior) super.clone();
		warrior3.weapon = (Weapon)this.weapon.clone();
		return warrior3;
	}

}

class Weapon implements Cloneable
{
	String type_one;
	String type_two ;
	String type_three;
	String type_four;
	
	public Weapon(String type_one, String type_two, String type_three, String type_four) {
		
		this.type_one = type_one;
		this.type_two = type_two;
		this.type_three = type_three;
		this.type_four = type_four;
	}
	
	public Object clone() throws CloneNotSupportedException
	{
		return super.clone();
	}
}
