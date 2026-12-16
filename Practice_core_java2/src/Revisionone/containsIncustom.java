package Revisionone;

import java.util.ArrayList;

public class containsIncustom {
	
	public static void main(String[] args)
	{
		ArrayList<King> arr = new ArrayList<King>();
		
		arr.add(new King("Alekzander",101));
		
		arr.add(new King("Porus",10));
		arr.add(new King("Chandragupt",111));
		
		System.out.println(arr);
		
		System.out.println(arr.contains(new King("Alekzander",101)));
	}

}

class King
{
	String name;
	int win;
	
	public King(String name,int win)
	{
		super();
		this.name = name;
		this.win = win;
	}
	
	public String toString()
	{
		return "Name:"+name+ " Wins:"+win;
	}
	
	public boolean equals(Object obj)
	{
		King k = (King)obj;
		return this.name.equals(k.name) && this.win == k.win; 
	}
}
