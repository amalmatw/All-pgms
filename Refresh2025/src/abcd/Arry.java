package abcd;

import java.util.Scanner;

public class Arry {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	System.out.println("Enter n & m");
	Scanner sc=new Scanner(System.in);
 int n=sc.nextInt();
 int m=sc.nextInt();
	int a[]=new int[n];
	int b[][]=new int[m][n];
	for(int i=0;i<m;i++)
		for(int j=0;j<n;j++)
	{
		System.out.println("Enter numbers");
		 b[i][j]=sc.nextInt();
		
	}
	//System.out.println("Array size"+b.length);
	
	System.out.println("Entered numbers");
//	for(int c[]:b)
//		for(int d:c)
//	{
//		System.out.print(d);
//		System.out.println("");
//
//		
//	}
	for(int i=0;i<m;i++)
	{
		for(int j=0;j<n;j++)
		{
			System.out.print(b[i][j]);
		}
		System.out.println("");}
	}

}
