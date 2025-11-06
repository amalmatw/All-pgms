package demo;

import java.util.Scanner;

public class Positivenum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 5 numbers");
		int sum=0;
		for(int i=0;i<5;i++)
		{
			int a=sc.nextInt();
			
			if(a>0)
			{
				sum=a+sum;
			}
			
		}
		System.out.println("Sum= "+sum);

	}

}
