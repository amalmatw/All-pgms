package ref;

import java.util.Scanner;

public class Pgmmethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 2 numbers ");
		int a=sc.nextInt();
		int b=sc.nextInt();
		Pgmmethod p=new Pgmmethod();
		p.add(a, b);
		
	}
	public void add(int c, int d)
	{ int sum=0;
	sum=c+d;
	System.out.println("Sum ="+sum);
		
	}

}
