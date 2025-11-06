package rough;

import java.util.Scanner;

public class Sumofint {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of entries req"); 
		int n=sc.nextInt();
		System.out.println("Enter numbers");
		int a[]=new int[n];
		for(int i=0;i<n;i++)
		{
		a[i]=sc.nextInt();
		}
		Sumofint smi=new Sumofint();
		System.out.println("Sum of even num: "+smi.even(a));
		System.out.println("Sum of odd num: "+smi.odd(a));
		
	}
	public int even(int a[])
	{
		int sum1=0;
		
		for(int b:a)
		{
			if(b%2==0)
			{
				sum1=sum1+b;
			}
		}
		return sum1;
	}
	public int odd(int a[])
	{
int sum2=0;
		
		for(int b:a)
		{
			if(b%2!=0)
			{
				sum2=sum2+b;
			}
		}
		return sum2;
	}

}
