package StreamApIOperations;

import java.util.Comparator;
import java.util.List;

public class MinAndMaxnumber {
	
	public static void main(String[] args)
	{
	    List<Integer> number = List.of(12,22,34,44,33,50);
	    
	    int min = number.stream()
                .min(Comparator.naturalOrder())
                .get();

         int max = number.stream()
                .max(Comparator.naturalOrder())
                .get();

         System.out.println("Minimum = " + min);
         System.out.println("Maximum = " + max);
	}

}
