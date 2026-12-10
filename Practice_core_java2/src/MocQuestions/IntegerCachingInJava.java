package MocQuestions;

public class IntegerCachingInJava {
	
	public static void main(String[] args)
	{
		Integer i1 = Integer.valueOf(-126);
		Integer i2 = Integer.valueOf(-126);
		
		//Integer i1 = new Integer(126);
		//Integer i2 = new Integer(126);
		
		System.out.println(i1==i2);
	}

}
