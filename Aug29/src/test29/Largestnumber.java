package test29;

import java.util.Scanner;

public class Largestnumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of entries requied");
		int n=sc.nextInt();
		
		System.out.println("Enter numbers");
		int a[]=new int[n];
		
		int large=a[0];
		
		for(int i=0;i<n;i++)
		{
			a[i]=sc.nextInt();
			if(a[i]>large)
				
			{
				large=a[i];
			}
		}
		System.out.println("Largest number ="+large);

	}

}
