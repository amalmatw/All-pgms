package demo;

import java.util.Scanner;

public class Largest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 5 numbers");
		
		int large=Integer.MIN_VALUE;
	
		for(int i=0;i<5;i++)
		{
			
			 int a=sc.nextInt();
			 
			 if(a>large)
			 {
				 large =a;
			 }
			 
			
			
			 
			
		}
		
		System.out.println("the largest number "+large);
				

	}

}
