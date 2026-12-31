package StreamApi_Practice;

import java.util.stream.IntStream;

public class rangeclosedfun {
	
	public static void main(String[] args)
	{
		IntStream.rangeClosed(0, 20)
		.filter((i)->{return i%2!=0;})
		.forEach((i)->{System.out.println(i);});
	}

}
