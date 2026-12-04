package Revision_core_Java;

public class findlowestnumber {
	
	public static void main(String[] args)
	{
		double[] arr = {12.22,24.9,34.7,66.2,22.11};
	    double num = 2147483647;
	    
	    for(int i=0;i<arr.length;i++)
	    {
	    	if(arr[i]<num)
	    	{
	    		num = arr[i];
	    	}
	    }
	    
	    System.out.println(num);
	}

}
