package ref;

import java.util.Scanner;

public class Pgmevn {
	
	public static void main(String[] Args)
	{
		System.out.println("Enter number of enteries");
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		System.out.println("Enter a number");
		for(int i=0;i<n;i++)
		{
			int a=sc.nextInt();
		
		
		
		if(a%2==0)
		{
			System.out.println("Even number");
			
		}
		else
		{
			System.out.println("Odd number");
		}
	}

}}
