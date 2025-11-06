package test123;

import java.util.Scanner;

public class Sumofeo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int esum=0;
		int osum=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of entries");
		int n=sc.nextInt();
		int a[]=new int[n];
		Sumofeo eo=new Sumofeo();
		System.out.println("Enter numbers");
		for(int i=0;i<n;i++)
		{
			a[i]=sc.nextInt();
	
		}
		
		System.out.println("Even sum="+eo.evensum(a));
		System.out.println("Odd sum="+eo.oddsum(a));
		
		
		

	}
	
	public int evensum(int a[])
	{
		int sum=0;
		for(int b:a)
		{
			if(b%2==0)
			{
				sum=sum+b;
			}
		}
		return sum;
		
	}
	public int oddsum(int a[])
	{
		
		int sum=0;
		for(int b:a)
		{
			if(b%2!=0)
			{
				sum=sum+b;
			}
		}
		return sum;
	}

}
