package test29;

import java.util.Scanner;

public class ClassM {

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 3 number");
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
		Zebra ze=new Zebra();
		ze.values(a,b,c);
		ze.sum();

	}
	
	

}
class Zebra
{
	int a,b,c;
	
	public void values(int a,int b,int c)
	{
		this.a=a;
		this.b=b;
		this.c=c;
		
	}
	public void sum()
	{
		int sum=0;
		sum=a+b+c;
		System.out.println(sum);
	}
	
	
}