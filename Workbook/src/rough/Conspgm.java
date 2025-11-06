package rough;

import java.util.Scanner;

public class Conspgm {

	int a,b,c;
	int sum=0;
	 
	public Conspgm(int a,int b, int c)
	{
		this.a=a;
		this.b=b;
		this.c=c;
	}
	
	public void sum()
	{
		sum=a+b+c;
		System.out.println("sum is "+sum);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 3 numbers");
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
		Conspgm cp=new Conspgm(a,b,c);
		cp.sum();
		
		
		

	}

}
