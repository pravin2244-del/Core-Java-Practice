package Hashtable;

import java.util.Hashtable;

public class hashtableforbalance {
	
	public static void main(String[] args)
	{
		Hashtable<Integer,Double> customer = new Hashtable<Integer,Double>();
		
		customer.put(1001, 7875575.00);
		customer.put(1002, 76758575.00);
		customer.put(1003,5454444.00);
		customer.put(1004, 7875575.00);
		customer.put(1005, 76758575.00);
		customer.put(1006,54544555.00);
		
		System.out.println(customer);
		
		System.out.println("account balance:"+customer.get(1001));
		
		customer.put(1001, 222222.0);
		
		System.out.println("updated balance:"+customer.get(1001));
		
		
	}

}
