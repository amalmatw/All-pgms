package abcd;

import java.util.Scanner;

public class Method01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter 2 numbers");
		
		Method01 m1=new Method01();
		
		//no return type, no parameter
		
	m1.sum();
		
		
		

	}
	public void sum()
	{
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=a+b;
		System.out.println(c);
	
	}
}
