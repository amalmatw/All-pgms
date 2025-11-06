package abcd;

import java.util.Scanner;

public class Major {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the entries required");
		int n=sc.nextInt();
		System.out.println("Enter ages");
		int a[]=new int[n];
		for(int i=0;i<n;i++)
		{
		 a[i]=sc.nextInt();
		
//		if(a>18)
//		{
//			System.out.println(a+"-->Major");
//		}
//		else
//		{
//			System.out.println(a+"-->Minor");
//		}
		}
		System.out.println("Age details");
		for(int b:a)
		{
			if(b>18)
			{
				System.out.println(b+"-->Major");
			}
			else
			{
				System.out.println(b+"-->Minor");
			}
		}
		
		

	}

}
