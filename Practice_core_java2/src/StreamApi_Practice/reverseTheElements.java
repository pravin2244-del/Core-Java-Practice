package StreamApi_Practice;

import java.util.List;

public class reverseTheElements {
	
	public static void main(String[] args)
	{
		List<String> elements = List.of("caraxes","tyssarion","vermithor","vager");
		
		elements.stream()
		        .map((i)->{ return new StringBuffer(i);})
		        .map((i)->{ return i.reverse();})
		      
		        .forEach((i)->{System.out.println(i);});
	}

}
