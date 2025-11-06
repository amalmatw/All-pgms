package test29;

import java.util.Scanner;

public class Method2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Method2 m=new Method2();
		System.out.println(m.add());

	}
	
	public int add()
	{
		int sum=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 2 numbers");
		int a=sc.nextInt();
		int b=sc.nextInt();
		sum=a+b;
		return sum;
		
	}

}
