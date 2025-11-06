package test29;

import java.util.Scanner;
class Sub
{
	public static void subst()
	{
		Scanner sc=new Scanner(System.in);
		int sub=0;
		System.out.println("Enter two number");
		int a=sc.nextInt();
		int b=sc.nextInt();
		sub=a-b;
		System.out.println("Sub ="+sub);
	}
}
public class Sum {

	public static void main(String args[])
	{
		//Sub ss=new Sub();
		Scanner sc=new Scanner(System.in);
		int sum=0;
		System.out.println("Enter two number");
		int a=sc.nextInt();
		int b=sc.nextInt();
		sum=a+b;
		System.out.println("Sum ="+sum);
	//	ss.subst();
		Sub.subst();
	}
}
