package StreamApi_Practice;

import java.util.List;

public class limitintermediateoperation {
	
	public static void main(String[] args)
	{
		List<Integer> l = List.of(12,10,13,14,15,16,18,19);
		
		l.stream()
		 // .limit(4)
		  .skip(7)
		  .forEach((i)->{System.out.println(i);});
	}

}
