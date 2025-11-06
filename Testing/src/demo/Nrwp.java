package demo;

import java.util.Scanner;

public class Nrwp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		
		Nrwp n=new Nrwp();
		n.sum(a,b);
		

	}
	
	public void sum(int a, int b)
	{
		int sum=0;
		sum=a+b;
		System.out.println("sum="+sum);
		
	}

}
