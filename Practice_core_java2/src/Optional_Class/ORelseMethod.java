package Optional_Class;

import java.util.Optional;

public class ORelseMethod {
	
	public static void main(String[] args)
	{
		Optional<String> ops = Optional.ofNullable("north");
		
		System.out.println(ops);
		
		System.out.println(ops.orElse("south").toUpperCase());
	}

}
