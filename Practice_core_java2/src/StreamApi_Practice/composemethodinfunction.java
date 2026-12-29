package StreamApi_Practice;

import java.util.function.Function;

public class composemethodinfunction {
	
	public static void main(String[] args)
	{
		Function<String,Integer> fun = (s)->{ return s.length();};
		
		Function<String,Integer> fun2 = fun.compose((s)->{return s.toUpperCase();});
		
		System.out.println(fun2.apply("remember"));
	}

}
