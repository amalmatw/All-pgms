package abcd;

import java.util.Scanner;

public class Sumevenodd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Enter entry required");
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int a[]=new int[n];
		int Esum=0;
		int Osum=0;
		System.out.println("Enter the numbers");
		for(int i=0;i<n;i++)
		{
			a[i]=sc.nextInt();
			
			
		}
		
		for(int b:a)
		{
			if(b%2==0)
			{
				Esum=Esum+b;
			}
			else
			{
				Osum=Osum+b;
			}
		}
		System.out.println("Even sum ="+Esum);
		System.out.println("Odd sum="+Osum);

	}

}
