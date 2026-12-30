package StreamApi_Practice;

import java.util.function.BiFunction;

public class BifunctioninStreamApi {
	
	public static void main(String[] args)
	{
		BiFunction<String,Integer,Integer> fun = (i,j)->{return i.length()+j*j;};
		
		System.out.println(fun.apply("Rohit",22));
	}

}
