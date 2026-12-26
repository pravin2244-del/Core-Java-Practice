package StreamApIOperations;

import java.util.function.BiFunction;

public class BifunctionandBinaryOperator {
	
	public static void main(String[] args)
	{
		BiFunction<String,Double,Integer> function = (s,s2)->{return
				 s.length()+s2.intValue();
		};
		
		System.out.println(function.apply("abcd",90.44));
	}

}
