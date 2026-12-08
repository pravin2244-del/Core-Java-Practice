package Revision_one;

import java.util.concurrent.Callable;

public class CallableInterface {
	
	public static void main(String[] args) throws Exception
	{ 
		/*
		 * functional interface
		 * abstract method:- call()
		 * it returns something
		 */
		Callable<String> c1 = ()->{return "King Kohali";};
		
		Callable<String> c2 = ()->{return "Loin";};
		
		System.out.println(c1.call());
		
		System.out.println(c2.call());
	}

}
