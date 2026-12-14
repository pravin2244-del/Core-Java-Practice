package Type_Erasure;

import java.util.ArrayList;

public class TypeErasureincollection {
	public static void main(String[] args)
	{
	
	ArrayList<Integer> arr = new ArrayList<Integer>();
	
	ArrayList<String> arr2 = new ArrayList<String>();
	
	System.out.println(arr.getClass().equals(arr2.getClass()));

}
	
}
