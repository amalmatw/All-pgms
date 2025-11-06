package abcd;

import java.util.Scanner;

public class Conditionst {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a,b,c;
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 3 values");
		a=sc.nextInt();
		b=sc.nextInt();
		c=sc.nextInt();
		
	/*	if(a>b && a>c)
		{
			System.out.println(a + " is greater");
		}
		else if(b>a && b>c)
		{
			System.out.println(b + "is greater");
		}
		else
		{
			System.out.println(c+ "is greater");
		}
		*/
		if(a>b)
		if(a>c) {
			System.out.println("A is greater");
		}
		else if(b>a && b>c)
		{
			System.out.println("B is greater");
		}
		else
		{
			System.out.println("C is greater");
		}

	}

}
