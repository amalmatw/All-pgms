package test123;

import java.util.Scanner;

public class Valueusingconstrucctor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 2 numbers");
		int a=sc.nextInt();
		int b=sc.nextInt();
		Testt tt=new Testt(a,b);
		tt.sum();
		

	}

}
class Testt
{
	int a,b,sum=0;
	
	public Testt(int a, int b)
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