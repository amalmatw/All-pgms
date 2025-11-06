package demo;

import java.util.Scanner;

public class Wrwp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		Wrwp w=new Wrwp();
		System.out.println(w.sum(a,b));

	}
	
	public int sum(int a,int b)
	{
		int sum=0;
		sum=a+b;
		return sum;
		
	}
	

}
