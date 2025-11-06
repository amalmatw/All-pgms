package test123;

import java.util.Scanner;

public class Armstrng {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int a=sc.nextInt();
		int temp=a;
		int sum=0;
		int count=0;
		int fact=1;
		while(a>0)
		{
//			int b=a%10;
//			sum=sum*10+b;
//			a=a/10;
//			int b=a%10;
//			sum=sum+(b*b*b);
//			count=count+1;
//			a=a/10;
		
			
		}
		
	//	System.out.println("reverse "+sum);
		if(sum==temp)
		{
			System.out.println("Armstrong");
		}
		else
		{
			System.out.println("Not Armstrong");
		}
		
		System.out.println("Count "+count);

	}

}
