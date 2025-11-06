package test123;

import java.util.Scanner;

public class Pgm1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	
		Scanner sc=new Scanner(System.in);
		System.out.println("Entries required");
		int n=sc.nextInt();
		
		int a[]=new int[n];
		System.out.println("Enter numbers");
		
		for(int i=0;i<n;i++)
		{
			a[i]=sc.nextInt();
		}
		 int large=a[0];
		 
		 for(int b:a)
		 {
			 if(b>large)
			 {
				 large=b;
			 }
		 }
		 
		 System.out.println("Largest numbers"+large);
		

	}

}
