package demo;

import java.util.Scanner;

public class Nortypenopara {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		
//		Nortypenopara n=new Nortypenopara();
//		n.sum();
		Nortypenopara.sum();
		

	}
	public static void sum()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 2 numbers");
		int a=sc.nextInt();
		int b=sc.nextInt();
		int sum=0;
		sum=a+b;
		System.out.println(sum);
	}

}
