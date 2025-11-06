package abcd;

import java.util.Scanner;

public class Sumofdigits {
	
	static int sum=0;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int a=sc.nextInt();
		Sumofdigits.sum(a);

	}
	
	public static void sum(int a)
	{
		while(a>0)
		{
			int b=a%10;
			
			sum=sum+b;
			
			a=a/10;
			
			
		}
		
		System.out.println("Sum="+sum);
	}

}
