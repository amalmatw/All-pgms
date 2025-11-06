package abcd;

import java.util.Scanner;

public class Matrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of row & column of matrix 01");
		int m=sc.nextInt();
		int n=sc.nextInt();
		
		int a[][]=new int[m][n];
		
		System.out.println("Enter number of row & column of matrix 02");
		int p=sc.nextInt();
		int q=sc.nextInt();
		
		int b[][]=new int[p][q];
		int sum[][]=new int[m][n];
		
		if(m==p &&n==q)
		{
			System.out.println("Enter elements of matrix01");
			for(int i=0;i<m;i++)
			{
				for(int j=0;j<n;j++)
				{
					a[i][j]=sc.nextInt();
				}
			}
			
			System.out.println("Enter elments of matrix 02");
			
			for(int i=0;i<p;i++)
			{
				for(int j=0;j<q;j++)
				{
					b[i][j]=sc.nextInt();
				}
			}
			
			
			for(int i=0;i<m;i++)
			{
				for(int j=0;j<n;j++)
				{
					sum[i][j]=a[i][j]+b[i][j];
				}
			}
			System.out.println("-----------Matrix01---------");
			for(int c[]:a)
			{
			for(int d:c)	
			{
				System.out.print(d+" ");
			}
			System.out.println();
			}
			System.out.println("-----------Matrix02---------");
			for(int e[]:b)
			{
				for(int f:e)
				{
					System.out.print(f+" ");
				}
				System.out.println();
			}
			System.out.println("-----------Matrix Addition---------");
			for(int s[]:sum)
			{
				for(int x:s)
				{
					System.out.print(x+" ");
				}
				System.out.println();
			}
			
			System.out.println("Size of resultant matrix"+sum.length);
			
		}
		else
		{
			System.out.println("Operation not possible");
		}

	}

}
