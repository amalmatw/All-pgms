package abcd;

import java.util.Scanner;

public class Matrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the rows and columns");
		Scanner sc=new Scanner(System.in);
		int m=sc.nextInt();
		int n=sc.nextInt();
		
		System.out.println("Enter elements");
		
		int a[][]=new int[m][n];
		
		for(int i=0;i<m;i++)
		{
			for(int j=0;j<n;j++)
			{
				a[i][j]=sc.nextInt();
			}
		}
		System.out.println("The matrix is");
		
		for(int b[]:a)
		{
			for(int c:b)
			{
				System.out.print(c+" ");
			}
			System.out.println(" ");
		}

	}

}
