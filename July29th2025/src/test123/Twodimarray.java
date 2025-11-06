package test123;

import java.util.Scanner;

public class Twodimarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of rows & coloumns of matrix 1");
		int m=sc.nextInt();
		int n=sc.nextInt();
		System.out.println("Enter the rows & columns of matrix 2");
		int p=sc.nextInt();
		int q=sc.nextInt();
		int a[][]=new int[m][n];
		int b[][]=new int[p][q];
		int sum[][]=new int[m][n];
		System.out.println("Enter the elements of 1st matrix");
		
		for(int i=0;i<m;i++)
		{
			for(int j=0;j<n;j++)
			{
				a[i][j]=sc.nextInt();
			}
		}
		
		System.out.println("Enter the elements of 2nd matrix");
		
		for(int i=0;i<p;i++)
		{
			for(int j=0;j<q;j++)
			{
				b[i][j]=sc.nextInt();
			}
		}
		
		if(m==p && n==q)
		{
			for(int i=0;i<m;i++)
			{
				for(int j=0;j<n;j++)
				{
					sum[i][j]=a[i][j]+b[i][j];
				}
			}
			
		}
		else
		{
			System.out.println("Matrix addition not possible");
		}
		
		System.out.println("The result---->");
//		for(int i=0;i<m;i++)
//		{
//			for(int j=0;j<n;j++)
//			{
//				System.out.print(sum[i][j]+" ");
//			}
//			System.out.println();
//		}
		
		for(int s1[]:sum)
		{
			for(int s2:s1)
			{
				System.out.print(s2+" ");
				
			}
			System.out.println();
		}
		
		

	}

}
