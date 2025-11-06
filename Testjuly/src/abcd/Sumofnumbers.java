package abcd;

import java.util.Scanner;

public class Sumofnumbers {
// int a,b;
 int sum=0;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter 2 numbers");
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		Sumofnumbers s=new Sumofnumbers();
		System.out.println("Sum="+s.sum(a,b));
		

	}
	
//	public void sum()
//	{
//		System.out.println("Enter 2 numbers");
//		Scanner sc=new Scanner(System.in);
//		a=sc.nextInt();
//		b=sc.nextInt();
//		sum=a+b;
//		System.out.println("sum="+sum);
//		
//	}
//	public void sum(int a, int b)
//	{
//	
//		sum=a+b;
//		System.out.println("sum="+sum);
//		
//	}
//	public int sum()
//	{
//		System.out.println("Enter 2 numbers");
//		Scanner sc=new Scanner(System.in);
//		int a=sc.nextInt();
//		int b=sc.nextInt();
//		sum=a+b;
//		return sum;
//		
//	}
	public int sum(int a,int b)
	{
	
		sum=a+b;
		return sum;
		
	}
}
