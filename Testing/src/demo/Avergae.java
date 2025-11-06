package demo;

import java.util.Scanner;

public class Avergae {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 3 numbers");
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
		
		double Avg=0;
		 Avg=(a+b+c)/3.0;
		
		System.out.println(Avg);

	}

}
