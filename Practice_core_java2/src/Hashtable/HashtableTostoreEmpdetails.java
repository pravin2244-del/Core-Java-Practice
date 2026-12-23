package Hashtable;

import java.util.Hashtable;
import java.util.Map.Entry;

public class HashtableTostoreEmpdetails {
	
	public static void main(String[] args)
	{
		Hashtable<Integer,String> employee = new Hashtable<Integer,String>();
		
		employee.put(1, "Java developer");
		employee.put(2, "data anylytics");
		employee.put(3, "Python developer");
		employee.put(4, "react developer");
		employee.put(5, "software tester");
		
		System.out.println(employee);
		
		employee.remove(4);
		
		System.out.println(employee);
		
		System.out.println("Employee Details:");

        for(Entry<Integer, String> e : employee.entrySet())
        {
            System.out.println(e.getKey() + " = " + e.getValue());
        }
		
	}

}
