package StreamApi_Practice;

import java.util.List;
import java.util.stream.Collectors;

public class collectorstoListoperation {
	
	public static void main(String[] args)
	{
		List<Integer> list = List.of(98,44,55,33,22,66,90);
		
		List<Integer> update=list.stream()
		    .filter((i)->{return i>50;})
		    .collect(Collectors.toList());
		
		System.out.println(update);
	}

}
