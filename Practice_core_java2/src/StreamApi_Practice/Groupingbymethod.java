package StreamApi_Practice;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Groupingbymethod {
	
	public static void main(String[] args)
	{
		Map<Object, List<String>> names = List.of("puru","pravin","rohit","sumit","pooja","vada")
				
				.stream()
				.collect(Collectors.groupingBy((i)->(i.length())));
		
		System.out.println(names);
				
	}
	
	
   }
