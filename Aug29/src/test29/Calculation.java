package test29;

import java.util.Scanner;

public class Calculation {
	
	int a,b,c;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 3 numbers");
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
		Calculation cl=new Calculation(a,b,c);
		
		cl.sum();

	}
	 Calculation(int a,int b, int c)
	{
		this.a=a;
		this.b=b;
		this.c=c;
		
		
	}
	 public void sum()
	 {
		 int sum1=0;
		 sum1=a+b+c;
		 System.out.println(sum1);
		 
	 }

}
