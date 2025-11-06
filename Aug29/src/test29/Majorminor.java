package test29;

import java.util.Scanner;

public class Majorminor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of entries req");
		int n=sc.nextInt();
		System.out.println("Enter Ages");
		int age[]=new int[n];
		for(int i=0;i<n;i++)
		{
			age[i]=sc.nextInt();
			
		}
		
		System.out.println("The details ");
		for(int a:age)
		{
			if(a>18)
			{
				System.out.println(a+"-->Major");
			}
			else
			{
				System.out.println(a+"-->Minor");
			}
		}
		

	}

}
