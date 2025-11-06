package demo;

import java.util.Scanner;

public class One {
	
	
	
	public static void main(String[] args)
	{
//		Two t=new Two();
//		t.setvalues();
//		t.printvalues();
//		System.out.println(t.car);
//		System.out.println(Two.car);
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int a=sc.nextInt();
		System.out.println("Enter Name");
		String name=sc.next();
		System.out.println("Say what is your name?");
		sc.nextLine();
		String sen=sc.nextLine();
		System.out.println("enter number");
		int b=sc.nextInt();
		
		System.out.println(a);
		System.out.println(name);
		System.out.println(sen);
		System.out.println(b);
		
	}

}

class Two
{
	int a;
	String name;
	static String car="BMW";
	
	public void setvalues()
	{
		a=10;
		name="Jose";
		
	}
	public void printvalues()
	{
		System.out.println("Name is "+name);
	}
}
