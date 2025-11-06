package ref;

import java.util.Scanner;

public class Pgm3num {
	
	public static void main(String[] args)
	{
		int a,b,c;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 3 numbers");
		
		a=sc.nextInt();
		b=sc.nextInt();
		c=sc.nextInt();
		
		if(a>b && a>c)
		{
		
			System.out.println("A="+a+" is greater");
		}
		else if(b>c && b>a)
		{
			System.out.println("B="+b+"is greater");
		}
		else
		{
			System.out.println("C="+c+"is greater");
		}
		}
		
				
	}


