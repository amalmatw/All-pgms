package demo;

import java.util.Scanner;

public class Singledim {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of array");
		int n=sc.nextInt();
		
		int a[]=new int[n];
		System.out.println("Enter values");
		for(int i=0;i<n;i++)
		{
			 a[i]=sc.nextInt();
		}
		System.out.println("Length of the array"+a.length);
		System.out.println("Enter values are");
//		for(int i=0;i<n;i++)
//		{
//			System.out.println(a[i]);
//		}
		
		for(int b:a)
		{
			System.out.println(b);
			;
		}
		

	}

}
