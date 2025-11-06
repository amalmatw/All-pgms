package demo;

import java.util.Scanner;

public class Matrixfor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no: of rows & columns");
		int m=sc.nextInt();
		int n=sc.nextInt();
		
		System.out.println("Enter numbers");
		int a[][]=new int[m][n];
		
		for(int i=0;i<m;i++)
		{
		for(int j=0;j<n;j++)
		{
			a[i][j]=sc.nextInt();
			
		}
		
		}
		System.out.println("The matrix");
		for(int i=0;i<m;i++)
		{
		for(int j=0;j<n;j++)
		{
			System.out.print(a[i][j]);
			System.out.print("  ");
		}
		System.out.println("  ");
		}
	}

}
