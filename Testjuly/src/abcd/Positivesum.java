package abcd;

import java.util.Scanner;

public class Positivesum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int sum=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of entries req");
		int n=sc.nextInt();
		System.out.println("Enter numbers");
		int a[]=new int[n];
	
		int i=0;
		
		while(i<n)
		{
			a[i]=sc.nextInt();
			
			i++;
		}
		
		for(int b:a)
		{
			if(b>0)
			{
				sum=sum+b;
			}
		}
		
		System.out.println("Sum="+sum);

	}

}
