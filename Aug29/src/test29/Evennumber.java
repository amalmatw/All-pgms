package test29;

import java.util.Scanner;

public class Evennumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the entries req");
		int n=sc.nextInt();
		System.out.println("Enter numbers");
		int a[]=new int[n];
		for(int i=0;i<n;i++)
		{
			a[i]=sc.nextInt();
		}
		System.out.println(a.length);
		for(int b:a)
		{
			if(b%2==0)
			{
				System.out.println(b+"-->Even");
			}
			else
			{
				System.out.println(b+"-->Odd");
			}
		}

	}

}
