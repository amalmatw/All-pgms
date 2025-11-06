package rough;

import java.util.Scanner;

public class TwoDarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter number of rows & columns");
		int m=sc.nextInt();
		int n=sc.nextInt();
		
		System.out.println("Enter numbers");
		int a[][]=new int[m][n];
		
		for(int i=0; i<m; i++)
		{
			for(int j=0;j<n;j++)
			{
				a[i][j]=sc.nextInt();
				
			}
		}
		
		for(int[] b: a)
		{
			for(int c:b)
			{
			System.out.print(c+" ");
			//System.out.println(" ");
			
		}System.out.println();
		}

	}

}
