package abcd;

import java.util.Scanner;

public class Oddeven {
	
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter entries");
		int n=sc.nextInt();
		System.out.println("Enter numbers");
		int a[]=new int[n];
		
		for(int i=0;i<n;i++)
		{
			a[i]=sc.nextInt();
		}
		
		for(int b:a)
		{
			
			
			if(b%2==0)
			{
				System.out.println(b+ "-->even");
			}
			else
			{
				System.out.println(b+"-->odd");
			}
			
		}
		
		
	}

}
