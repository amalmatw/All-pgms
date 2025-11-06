package abcd;

import java.util.Scanner;

public class Method03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//no return type, with parameter
		System.out.println("Enter 2 numbers");
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		Method03 m3=new Method03();
		m3.sum(a,b);
		

	}
	public void sum(int a,int b)
	{
		int c=a+b;
		System.out.println(c);
		
	}

}
