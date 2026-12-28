package StreamApi_Practice;

import java.util.function.Predicate;

public class AndMethodinPredicate {
	
	public static void main(String[] args)
	{
		Predicate<Integer> pred = (x)->{return x*10==200;};
		
		Predicate<Integer> pred2 = pred.and((x)->x>10);
		/**
		 * if both conditions are true if and only if 
		 * output is true
		 */
		
		System.out.println(pred2.test(20));
	}

}
