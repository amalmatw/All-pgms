package demo;

import java.util.Scanner;

public class Decison {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 3 numbers");
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
//		if(a>b && a>c)
//		{
//			System.out.println("Greater "+a);
//		}
//		else if(b>a && b>c)
//		{
//			System.out.println("Greater"+b);
//		}
//		else
//		{
//			
//			
//			System.out.println("Greater"+c);
//		}
		if(a>b)
			if(a>c)
			{
				System.out.println("Greater "+a);
			}
			else
			{
				System.out.println("hello");
			}

	}

}
