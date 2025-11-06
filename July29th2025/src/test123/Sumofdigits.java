package test123;

import java.util.Scanner;

public class Sumofdigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Sumofdigits sd=new Sumofdigits();
		sd.sum();
		

	}
	
	public void sum()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int a=sc.nextInt();
		int sum=0;
		
		while(a>0)
		{
			int b=a%10;
			sum=sum+b;
			a=a/10;
		}
		
		System.out.println("Sum"+sum);
	}

}
