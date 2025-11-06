package abcd;

import java.util.Scanner;

public class Method02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter 2 numbers");
		
		//With return type, no parameters
		
		Method02 m2=new Method02();
		System.out.println(m2.sum());

	}
	public int sum()
	{
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=a+b;
		return c;
				
		
	}

}
