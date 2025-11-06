package abcd;

import java.util.Scanner;

public class Decisoin {
	
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter 5 numbers");
		
		int a[]=new int[5];
		
		for(int i=0;i<5;i++)
		{
			a[i]=sc.nextInt();
			
			
		}
		int l=a[0];
		
		for(int b:a)
		{
			
			if(l>b)
			{
				System.out.println("Largest is "+l);
			}
			l=b;
			
			
			
		}
		
				}

}
