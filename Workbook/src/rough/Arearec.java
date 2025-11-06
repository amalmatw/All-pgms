package rough;

import java.util.Scanner;

public class Arearec {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter length and breadth of rectangle");
		int a=sc.nextInt();
		int b=sc.nextInt();
		Arearec are=new Arearec();
		are.area(a, b);

	}
	public void area(int a,int b)
	{
		int ar=a*b;
		System.out.println("Area ="+ar);
	}

}
