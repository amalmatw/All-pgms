package test29;

import java.util.Scanner;

public class Method1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Method1 m=new Method1();
		m.add();

	}
	
	public void add()
	{
		int sum=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 2 numbers");
		int a=sc.nextInt();
		int b=sc.nextInt();
		sum=a+b;
		System.out.println(sum);
		
	}

}
