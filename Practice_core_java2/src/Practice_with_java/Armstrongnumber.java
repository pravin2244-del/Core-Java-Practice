package Practice_with_java;

import java.util.Scanner;

public class Armstrongnumber {
	
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int num = sc.nextInt();

        int original = num;
        int sum = 0;

        while (num > 0) 
        {

            int rem = num % 10;

            sum = sum + (rem * rem * rem);

            num = num / 10;
        }

        if (sum == original)
        {
            System.out.println(" is an Armstrong number");
        } 
        else
        {
            System.out.println(" is not an Armstrong number");
        }

        sc.close();
	}

}
