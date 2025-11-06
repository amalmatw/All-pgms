package test29;

import java.util.Scanner;

public class Counter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int a=sc.nextInt();
		
		int count=0;
		int sum=0;
		
		while(a>0)
		{
		
		
			a=a/10;
			count=count+1;
		}
		
		System.out.println(count);

	}

}
