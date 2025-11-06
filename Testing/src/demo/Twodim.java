package demo;

import java.util.Scanner;

public class Twodim {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the values of m & n");
		int m=sc.nextInt();
		int n=sc.nextInt();
		
		int a[][]=new int[m][n];
		int b[][]=new int[m][n];
		int s[][]=new int[m][n];
		System.out.println("Enter elements of 1st matrix");
		for(int i=0;i<m;i++)
			for(int j=0;j<n;j++)
			{
				a[i][j]=sc.nextInt();
		}
		
		System.out.println("Enter elements of 2nd matrix");
		for(int i=0;i<m;i++)
			for(int j=0;j<n;j++)
			{
				b[i][j]=sc.nextInt();
			}
		
		System.out.println("The sum of matrix");
		
		for(int i=0;i<m;i++)
		{
			for(int j=0;j<n;j++)
		{
				s[i][j]=a[i][j]+ b[i][j];
			System.out.print(s[i][j]);
			
			
		}
		System.out.println(" ");

	}

}}
