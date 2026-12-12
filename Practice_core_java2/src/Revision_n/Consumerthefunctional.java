package Revision_n;

import java.util.function.Consumer;

public class Consumerthefunctional {
	
	public static void main(String[] args)
	{
		Consumer<String> con = (t)->{System.out.println(t.toUpperCase());};
		
		con.accept("notttty");
	}

}
