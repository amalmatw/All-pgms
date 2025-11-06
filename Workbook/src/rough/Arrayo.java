package rough;

import java.util.Scanner;

public class Arrayo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter number of entries required");
		int n=sc.nextInt();
		int a[]=new int[n];

		for(int i=0;i<n;i++)
		{
			System.out.println("Enter numbers ");
			a[i]=sc.nextInt();
		}
//		for(int i=0;i<n;i++)
//		{
//			System.out.println("the entered numbers: "+a[i]);
//			
//		}
		
		for(int b: a)
		{
			System.out.println("the entered number:  "+b);
		}

	}

}
