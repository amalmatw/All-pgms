package test123;

import java.util.Scanner;

public class Valueusingobj {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		Totest tt=new Totest();
		System.out.println("Enter 2 numbers");
		tt.a=sc.nextInt();
		tt.b=sc.nextInt();
		tt.sum();

	}

}

class Totest
{
	int a; int b; int sum=0;
	
	public void sum()
	{
		sum=a+b;
		System.out.println(sum);
	}
}
