package test123;

import java.util.Scanner;

public class Valueusingmethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 2 numbers");
		int a=sc.nextInt();
		int b=sc.nextInt();
		Tost ts=new Tost();
		ts.values(a,b);
		ts.sum();
		

	}

}
class Tost
{
	int a; int b;int sum=0;
	
	public void values(int a,int b)
	{
		this.a=a;
		this.b=b;
	}
	
	public void sum()
	{
		sum=a+b;
		System.out.println(sum);
	}
}