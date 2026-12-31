package StreamApi_Practice;

import java.util.List;
import java.util.stream.Collectors;

public class joiningmethod {
	
	public static void main(String[] args)
	{
		String names= List.of("Rob","Stark","pravin","Jadhav")
		
	         .stream()
		     .collect(Collectors.joining("_"));
		
		System.out.println(names);
	}

}
