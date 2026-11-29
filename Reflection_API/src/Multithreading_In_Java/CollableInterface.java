package Multithreading_In_Java;

import java.util.concurrent.Callable;

public class CollableInterface {
	
	public static void main(String[] args) throws Exception
	{
		Callable<String> c =()->{return "hello";};
		
		System.out.println(c.call());
		
		Callable<Integer> i = ()->{ return 264;};
		
		System.out.println(i.call());
		
		
		/*Runnable r = ()->{System.out.println("hum raja hain");};
		
		r.run();*/
	}

}
