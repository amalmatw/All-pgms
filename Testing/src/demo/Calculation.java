package demo;

import java.util.Scanner;

public class Calculation {
	int a ,b,c;
	
	Calculation(int s1, int s2, int s3)
	{
		a=s1;
		b=s2;
		c=s3;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 3 numbers");
		int s1=sc.nextInt();
		int s2=sc.nextInt();
		int s3=sc.nextInt();
		Calculation cl=new Calculation(s1,s2,s3);
		cl.sum();
		

	}
	public void sum()
	{
		int sum=0;
		sum=a+b+c;
		System.out.println("Sum="+sum);
	}

}
