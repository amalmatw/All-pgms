package demo;

import java.util.Scanner;

public class Reverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int a=sc.nextInt();
		int sum=0;
		
		while(a>0)
		{
			int r=a%10;
			sum=sum*10+r;
			a=a/10;
		}
		System.out.println("The reverse of number ="+sum);
		
		
		

	}

}
