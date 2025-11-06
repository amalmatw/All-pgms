package demo;

import java.util.Scanner;

public class Sumofevenandodd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 5 numbers");
		int a[]=new int[5];
		int sum=0;
		for(int i=0;i<5;i++)
		{
			a[i]=sc.nextInt();
		}
		Sumofevenandodd s=new Sumofevenandodd();
		s.even(a);
		s.odd(a);

	}
	
	public void even(int a[])
	{
		int sum1=0;
		
		for(int b:a)
		{
			if(b%2==0)
			{
				sum1=sum1+b;
			}
		}
		System.out.println("even sum"+sum1);
		
		
	}
	
	public void odd(int a[]) {
		int sum2=0;
		for(int c:a)
		{
			if(c%2!=0)
			{
				sum2=sum2+c;
			}
		}
		System.out.println("odd sum"+sum2);
	}

}
