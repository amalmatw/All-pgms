package test123;

import java.util.Scanner;

public class Majorminor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of entries required");
		int n=sc.nextInt();
		//System.out.println("Enter age");
		System.out.println("Enter numbers");
		//int age[]=new int[n];
		int b[]=new int[n];
		for(int i=0;i<n;i++)
		{
		//	age[i]=sc.nextInt();
			b[i]=sc.nextInt();
		}
		
		for(int c:b)
		{
			
			if(c%2==0)
			{
				System.out.println(c+"is even number");
			}
			else
			{
				System.out.println(c+"is odd number");
			}
//			if(a>18)
//			{
//				System.out.println(a+"-->Major");
//			}
//			else
//			{
//				System.out.println(a+"-->minor");
//			}
		}
		

	}

}
