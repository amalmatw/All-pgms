package test29;

import java.util.Scanner;

public class Multiplication {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int a=sc.nextInt();
		Multiplication.multi(a);

	}
	
	public static void multi(int a)
	{
		for(int i=1;i<=10;i++)
		{
			System.out.println(a+" x "+i+" = "+a*i);
		}
		
	}

}
