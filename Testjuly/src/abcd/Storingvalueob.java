package abcd;

import java.util.Scanner;

public class Storingvalueob {

	int a,b;
	int sum=0;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 2 numbers");
		Storingvalueob ob=new Storingvalueob();
		ob.a=sc.nextInt();
		ob.b=sc.nextInt();
		System.out.println(ob.sum01());

	}

	public int sum01()
	{
		sum=a+b;
		return sum;
	}
}
