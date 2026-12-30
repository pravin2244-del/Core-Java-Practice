package StreamApi_Practice;

import java.util.function.Function;

public class Identitymethodinfunction {
	
	public static void main(String[] args)
	{
		Function<Integer,Integer> fun = Function.identity();
		
		System.out.println(fun.apply(100));
	}

}
