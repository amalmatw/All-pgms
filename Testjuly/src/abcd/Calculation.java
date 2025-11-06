package abcd;

import java.util.Scanner;

public class Calculation {
	
	int a,b,c;
	int sum=0;
	
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 3 numbers");
		int d=sc.nextInt();
		int f=sc.nextInt();
		int e=sc.nextInt();
		Calculation ca=new Calculation(d,e,f);
		ca.sum();
		
	}
	public Calculation(int d,int e,int f)
	{
		a=d;
		b=e;
		c=f;
	}
	
	public void sum()
	{
		sum=a+b+c;
		System.out.println("Sum="+sum);
	}

}
