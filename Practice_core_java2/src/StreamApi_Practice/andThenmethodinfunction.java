package StreamApi_Practice;

import java.util.List;
import java.util.function.Function;

public class andThenmethodinfunction {
	
	public static void main(String[] args)
	{
		List<String> list = List.of("lion","Tiger","wolf","fox","dog");
				
		Function<String,Integer> fun = (i)->{ return i.length();};
		
		Function<String,Integer> fun2 = fun.andThen((i)->{return i*i;});
		
		for(int i=0;i<list.size();i++)
		{
			System.out.println(fun2.apply(list.get(i)));
		}
	}

}
