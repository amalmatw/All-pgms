package test123;

import java.util.Scanner;

public class Addpostive {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Enter 5 numbers");
		Scanner sc=new Scanner(System.in);
		int a[]=new int[5];
		 int i=0;
		 int sum=0;
		while(i<5)
		{
			 a[i]=sc.nextInt();
			if(a[i]>0)
			{
				sum=sum+a[i];
			}
			
			i++;
		}
		System.out.println("Sum="+sum);

	}

}
