package StreamApi_Practice;

import java.util.function.Predicate;

public class negatemethodinpredicate {
	
	public static void main(String[] args)
	{
		Predicate<Integer> pred = (a)->{ return a%3==0;};
		
		System.out.println(pred.test(21));
		
		Predicate<Integer> pred2 = pred.negate();
		
		System.out.println(pred2.test(21));
	}

}
