package StreamApi_Practice;

import java.util.function.Predicate;

public class OrMethodinPredicate {
	
	public static void main(String[] args)
	{
		Predicate<String> pred = (a)->{ return a.length()==5;};
		
		Predicate<String> pred2 = pred.or((a)->{return a.length()%2==0;});
		
		System.out.println(pred2.test("hastinapur"));
	}

}
