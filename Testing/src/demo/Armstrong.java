package demo;

import java.util.Scanner;

public class Armstrong {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int a=sc.nextInt();
		int temp=a;
		int sum=0;
		
	   //for(int i=0;i<=a+2;i++)
		   while(a>0)
	   {
		   
		   int r=a%10;
		   sum=sum+r*r*r*r;
		   System.out.println(sum);
		   a=a/10;
	   }
		if(temp==sum)
		{
			System.out.println("Armstrong number");
		}
		else 
		{
			System.out.println("Not armstrong");
		}

	}

}
