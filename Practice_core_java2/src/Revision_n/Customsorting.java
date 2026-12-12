package Revision_n;

import java.util.Comparator;
import java.util.TreeSet;

public class Customsorting {
	
	public static void main(String[] args)
	{
		TreeSet<Cricket> set = new TreeSet<Cricket>(new Runs());
		
		set.add(new Cricket("rohit",20000,59.5));
		
		set.add(new Cricket("virat",29000,60.5));
		set.add(new Cricket("sachin",33000,62.5));
		
		System.out.println(set);
		
	}

}

class Cricket //implements Comparable<Cricket>
{
	String name;
	int runs;
	double average;
	
	
	public Cricket(String name,int runs,double average)
	{
		super();
		this.name = name;
		this.runs = runs;
		this.average = average;
	}


	/*@Override
	public int compareTo(Cricket o) {
		
		return Double.compare(o.runs, this.runs);
	}*/
	
	public String toString()
	{
		return "name:"+name+ " Runs:"+runs+ " Average:"+average;
	}


}

class Runs implements Comparator<Cricket>
{

	@Override
	public int compare(Cricket o1, Cricket o2) {
		
		return Integer.compare(o1.runs ,o2.runs);
	}
	
}

class name implements Comparator<Cricket>
{

	@Override
	public int compare(Cricket o1, Cricket o2) {
		// TODO Auto-generated method stub
		return o1.name.compareTo(o2.name);
	}
	
}
