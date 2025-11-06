package abcd;

import java.util.Scanner;

public class Sumofoe {

	int esum=0,osum=0;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 5 numbers");
		int a[]=new int[5];
		Sumofoe ss=new Sumofoe();
		for(int i=0;i<5;i++)
		{
		 a[i] =sc.nextInt();
		 
		}
		
		ss.sumo(a);
		 ss.sume(a);
		
		

	}
	
	public void sumo(int a[])
	{
		for(int b:a)
		{
			if(b%2==0)
			{
				esum=esum+b;
			}
		}
		System.out.println("Even sum="+esum);
		
	}
	public void sume(int a[])
	{
		for(int b:a)
		{
			if(b%2!=0)
			{
				osum=osum+b;
			}
		}
		System.out.println("Odd sum="+osum);
	}
	

}
