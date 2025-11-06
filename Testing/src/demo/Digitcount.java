package demo;

import java.util.Scanner;

public class Digitcount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int a=sc.nextInt();
		
		int count=0;
		
		while(a>0)
		{
			int r=a%10;
			count=count+1;
			a=a/10;
			
		}
		System.out.println(count);
		

	}

}
