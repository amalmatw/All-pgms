package test29;

import java.util.Scanner;

public class Whileloop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*System.out.println("Sum of natural numbers from 1 to 1000");
		
		int i=1;
		int sum=0;
		
		while(i<1001)
		{
			sum=sum+i;
			
			i++;
		}
System.out.println(sum);*/
		
		System.out.println("Enter number of entries req");
		Scanner sc=new Scanner(System.in);
		int sum=0;
		int n=sc.nextInt();
		
		System.out.println("Enter numbers");
		int a[]=new int[n];
		
		int i=0;
		
		while(i<n)
		{
			a[i]=sc.nextInt();
			if(a[i]>0)
			{
			sum=sum+a[i];	
			}
			i++;
		}
//		for(int i=0;i<n;i++)
//		{
//			a[i]=sc.nextInt();
//		}
//		
//		for(int b:a)
//		{
//			if(b>0)
//			{
//				sum=sum+b;
//				
//			}
//		}
		System.out.println(sum);
			
		
		
	}

}
