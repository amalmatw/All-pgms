package demo;

import java.util.Scanner;

public class Do {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int a=sc.nextInt();
		
		do
		{
			System.out.println("Hi");
			break;
		}while(a<5);
		
		

	}

}
