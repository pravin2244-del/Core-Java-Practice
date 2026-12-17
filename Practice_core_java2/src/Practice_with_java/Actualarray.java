package Practice_with_java;

public class Actualarray {
	
	public static void main(String[] args)
	
	{
		int a[] = {10,20,30};
		int b[] = a;
		
		b[0] = 99;
		
		System.out.println(a[0]);
	}

}
