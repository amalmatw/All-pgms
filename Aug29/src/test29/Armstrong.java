package test29;

import java.util.Scanner;

public class Armstrong {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int a=sc.nextInt();
		
		int temp=a;
		int sum=0;
		
		while(a>0)
		{
			int b=a%10;
			sum=sum+b*b*b;
			a=a/10;
		}
		
		if(sum==temp)
		{
			System.out.println("Armstrong number-->"+sum);
		}
		else
		{
			System.out.println("Not Armstrong number-->"+sum);
		}

	}

}
