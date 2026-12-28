package StreamApi_Practice;

import java.util.function.Consumer;
public class andThenmethodinconsumer {
	
	public static void main(String[] args)
	{
		Consumer<String> con = (i)->{System.out.println(i.length()%2);};
		
		Consumer<String> con2 = con.andThen((i)->{System.out.println(i.length()*2);});
		
		con2.accept("super");
	}

}
