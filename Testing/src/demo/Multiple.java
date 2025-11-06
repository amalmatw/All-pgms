package demo;

import java.util.Scanner;

public class Multiple {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int a=sc.nextInt();
		int m=1;
		for(int i=1;i<11;i++)
		{
		m=a*i;
		System.out.println(a+ "x"+i+"="+m);
		
		}

	}

}
