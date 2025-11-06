package demo;

import java.util.Scanner;

public class Withrnp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Withrnp w=new Withrnp();
		System.out.println(w.sum());

	}
	
	public int sum()
	{
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		int sum=0;
		sum=a+b;
		return sum;
		
	}

}
