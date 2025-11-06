package abcd;

import java.util.Scanner;

public class Calulation {
int a,b,c;

//Calulation(int a,int b,int c)
//{
//	this.a=a;
//	this.b=b;
//	this.c=c;
//}
//	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter 3 numbers");
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
//		Calulation cn=new Calulation(a,b,c);
		Calulation cn=new Calulation();
//		cn.a=sc.nextInt();
//		cn.b=sc.nextInt();
//		cn.c=sc.nextInt();
		cn.setvalue(a,b,c);
		cn.sum();
		

	}
	public void setvalue(int a, int b, int c)
	{
		this.a=a;
		this.b=b;
		this.c=c;
	}
	public void sum()
	{
		int sum=a+b+c;
		System.out.println(sum);
		
	}

}
