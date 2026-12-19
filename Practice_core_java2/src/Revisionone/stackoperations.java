package Revisionone;

import java.util.Stack;

public class stackoperations {
	
	public static void main(String[] args)
	{
		Stack<String> st = new Stack<String>();
		
		st.add("Pravin");
	    st.add("Porus");
	    st.add("Mohan");
	    st.add("soham");
	    st.add("rohan");
	    
	    
	   System.out.println(st);
	    
	   System.out.println(st.peek());
	   /*
	    * lifo manner
	    */
		
	  st.push("kaal");
	  
	  System.out.println(st);
	  
	  System.out.println(st.pop());
	  
	  System.out.println(st.get(2));
	  
	  
	  
	  
	    
	  
	}

}
