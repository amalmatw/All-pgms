package demo;

import java.util.Scanner;

public class Majmin {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter age of person");
		int a=sc.nextInt();
		if(a>18)
		{
		System.out.println("Major");	
		}
		else
		{
			System.out.println("Minor");
		}

	}

}
