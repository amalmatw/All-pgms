package test123;

import java.util.Scanner;

public class Singledimarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of entry required");
		int n=sc.nextInt();
		int a[]=new int[n];
		System.out.println("Enter numbers");
		
		
		for(int i=0;i<n;i++)
		{
			a[i]=sc.nextInt();
		}
		
		System.out.println("Entered numbers");
		
//		for(int i=0;i<n;i++)
//		{
//			System.out.println(a[i]);
//		}
		
		for(int b:a)
		{
			System.out.println(b);
		}
		
		System.out.println(a.length);

	}

}
