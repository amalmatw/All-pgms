package test29;

import java.util.Scanner;

public class Method4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Method4 m=new Method4();
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 2 numbers");
		int a=sc.nextInt();
		int b=sc.nextInt();
		System.out.println(m.add(a, b));
		

	}
	
	public int add(int a,int b)
	{
		int sum=0;
		sum=a+b;
		return sum;
		
	}

}
