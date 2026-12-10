package MocQuestions;

import java.util.List;

public class UniqueNumbersUsingStreamapi {
	
	public static void main(String[] args)
	{
	    List<Integer> list = List.of(11,11,12,12,50,50,20,20);
	    
	    list.stream()
	    .distinct()
	    .forEach((i)->System.out.println(i));
	}

}
