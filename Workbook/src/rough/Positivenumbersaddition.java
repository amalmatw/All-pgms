package rough;

import java.util.Scanner;

public class Positivenumbersaddition {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of enteries needed");
		int n=sc.nextInt();
		
		int sum=0;
		int i=0;
		while(i<n)
		{
		System.out.println("Enter a number");
		int a=sc.nextInt();
			if(a>0)
			{
				sum=sum+a;
							}
			else
			{
				System.out.println("pls enter a positive number");
			}
			i++;
		}
		System.out.println("sum ="+sum);

	}

}
