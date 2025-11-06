package test29;

import java.util.Scanner;

public class Avgof3 {
//	static int a[]=new int[3];
//	static int sum=0;
	int a;
	int b;
	int c;
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		Avgof3 av=new Avgof3();
		System.out.println("Enter 3 numbers");
		av.a=sc.nextInt();
		av.b=sc.nextInt();
		av.c=sc.nextInt();
//		for(int i=0;i<3;i++)
//		{
//			a[i]=sc.nextInt();
//			sum=sum+a[i];
//			
//			
//		}
		//double Avg=sum/3.0;
		av.average();
	}
	
	public void average()
	{
		double avg=(a+b+c)/3.0;
		System.out.println(avg);
	}

}
