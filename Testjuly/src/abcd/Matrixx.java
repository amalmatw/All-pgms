package abcd;

import java.util.Scanner;

public class Matrixx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner  sc=new Scanner(System.in);
		System.out.println("Enter number of row & column");
		int m=sc.nextInt();
		int n=sc.nextInt();
		
		System.out.println("Enter elements of matrix");
		int a[][]=new int[m][n];
		for(int i=0;i<m;i++)
		{
			for(int j=0;j<n;j++)
			{
				a[i][j]=sc.nextInt();
			}
		}
		
		Matrixx ma=new Matrixx();
		ma.mat(m,n,a);

	}
	public void mat(int m,int n,int a[][])
	{
		for(int i=0;i<m;i++)
		{
			for(int j=0;j<n;j++)
			{
				System.out.print(a[i][j]+" ");
			}
			System.out.println("   ");
		}
		
	}

}
