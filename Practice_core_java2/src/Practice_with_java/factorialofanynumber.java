package Practice_with_java;

import java.util.Scanner;

public class factorialofanynumber {
	
	public static void main(String[] args)
	{
		  Scanner sc = new Scanner(System.in);

	        System.out.print("Enter a number: ");
	        int num = sc.nextInt();

	        long fact = 1;

	        for (int i = 1; i <= num; i++) {
	            fact = fact * i;
	        }

	        System.out.println("Factorial of " + num + " is: " + fact);

	        sc.close();
	}

}
