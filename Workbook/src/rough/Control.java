package rough;

import java.util.Scanner;

public class Control {
	
	public static void main(String Args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Please enter 3 numbers A & B & C");
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
		
		if(a>b && a>c)
		{
			System.out.println("A is greater");
		}
		else if(b>a && b>c)
		{
			System.out.println("B is greater");
		}
		else {
			System.out.println("C is greater");
		}
	}

}
