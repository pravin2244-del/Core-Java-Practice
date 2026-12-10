package MocQuestions;

import java.util.HashMap;

public class countfrequencyofEachchar {
	
	public static void main(String[] args)
	{
		String s ="Ravan Rajya aeioiouaeiou"
				+ "";
		
		String str = s.toLowerCase();
		
		String[] arr = str.split(" ");
		
	    String momo = "";
	    
	    for(int i=0;i<arr.length;i++)
	    {
	    	momo = momo+arr[i];
	    }
	    
	    System.out.println(momo);
	    
	    char[] chars = momo.toCharArray();
	    
	    HashMap<Character,Integer> map = new HashMap<Character,Integer>();
	    
	    for(int i=1;i<chars.length;i++)
	    {
	    	
	    	if(chars[i]=='a' ||chars[i]=='e' || chars[i]=='i'  || chars[i]=='o' || chars[i]=='u')
	    	{
	    	if(map.containsKey(chars[i]))
	    	{
	    		int freq = map.get(chars[i])+1;
	    		
	    		map.put(chars[i],freq);
	    	}
	    	
	    	else
	    	{
	    		map.put(chars[i],1);
	    	}
	    }
	    }
	    
	    System.out.println(map);
	}

}
