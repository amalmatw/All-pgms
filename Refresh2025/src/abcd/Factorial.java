package abcd;

import java.util.Scanner;

public class Factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Enter a number");
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int fact=1;
		while(a>0)
		{
			fact=fact*a;
			a=a-1;
			
		}
		System.out.println(fact);

	}

}
