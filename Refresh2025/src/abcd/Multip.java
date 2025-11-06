package abcd;

import java.util.Scanner;

public class Multip {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("Enter a number for which multiplication table is required");
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		Multip m=new Multip();
		m.mul(a);
	}
public void mul(int a)
{
	for(int i=1; i<11;i++)
	{
		
		System.out.println(i +" X "+a +" = "+i*a);
	}
}
}
