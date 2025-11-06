package test29;

import java.util.Scanner;

public class Method3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Method3 m=new Method3();
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 2 numbers");
		int a=sc.nextInt();
		int b=sc.nextInt();
		m.add(a, b);
		

	}
	
	public void add(int a,int b)
	{
		int sum=0;
		sum=a+b;
		System.out.println(sum);
		
	}

}
