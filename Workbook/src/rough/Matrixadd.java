package rough;

import java.util.Scanner;

public class Matrixadd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of matrixces");
		int m=sc.nextInt();
		int n=sc.nextInt();
		int a[][]=new int[m][n];
		int b[][]=new int[m][n];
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
	
	for(int i=0;i<m;i++)
	{
		for(int j=0;j<n;j++)
		{
			b[i][j]=sc.nextInt();
		}
	}
	
	System.out.println("Enter the elements of 2nd matrix");
	
	for(int i=0;i<m;i++)
	{
		for(int j=0;j<n;j++)
		{
			sum[i][j]=a[i][j]+b[i][j];
			
		}
		
	}
	
	for(int[] t:sum)
	{
		for(int x:t)
		{
			System.out.print(x+" ");
			
		}
		System.out.println();
	}
	}
}
