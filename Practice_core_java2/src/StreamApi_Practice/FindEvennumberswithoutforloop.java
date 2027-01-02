package StreamApi_Practice;

import java.util.stream.IntStream;

public class FindEvennumberswithoutforloop {
	
	public static void main(String[] args)
	{
		IntStream.range(0, 20)
		.filter((i)->{return i%2==0;})
		.forEach((i)->{System.out.println(i);});
	
	}

}
