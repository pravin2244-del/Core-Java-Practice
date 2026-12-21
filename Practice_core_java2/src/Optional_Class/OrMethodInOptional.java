package Optional_Class;

import java.util.Optional;

public class OrMethodInOptional {
	
	public static void main(String[] args)
	{
		Optional<String> ops = Optional.ofNullable(null); //here NULL SO thats why is print mumbai
		
		Optional<String> ops2 = ops.or(()->{ return Optional.of("Mumbai");});
		//ops.or expects the supplier interfaces's lambda
		System.out.println(ops2);
	}

}
