package test29;

import java.util.Scanner;

public class Twodim {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter rows & columns of 1st matrix");
		int m=sc.nextInt();
		int n=sc.nextInt();
		int a[][]=new int[m][n];
		System.out.println("Enter rows & columns of 2nd matrix");
		int p=sc.nextInt();
		int q=sc.nextInt();
		int b[][]=new int[p][q];
		int sum[][]=new int[m][n];
		if(m==p && n==q)
		{
			System.out.println("Enter elements of 1st matrix");
			
			for(int i=0;i<m;i++)
			{
				for(int j=0;j<n;j++)
				{
					a[i][j]=sc.nextInt();
				}
			}
			
			System.out.println("Enter elements of 2nd matrix");
			for(int i=0;i<p;i++)
			{
				for(int j=0;j<q;j++)
				{
					b[i][j]=sc.nextInt();
				}
			}
			
			System.out.println("Sum of matrix");
			
			for(int i=0;i<m;i++)
			{
				for(int j=0;j<n;j++)
				{
					sum[i][j]=a[i][j]+b[i][j];
				}
			}
			
			for(int s[]:sum)
			{
			for(int s1:s)
			{
				System.out.print(s1+" ");
			}
			System.out.println(" ");
			}
		}
		else
		{
			System.out.println("Matrix addition not possible");
		}

	}

}
