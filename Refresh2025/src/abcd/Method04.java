package abcd;

import java.util.Scanner;

public class Method04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//with return type, with parameter
		
		System.out.println("Enter 2 numbers");
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		Method04 m4=new Method04();
		System.out.println(m4.sum(a,b));
	 

		}
	public int sum(int c,int d)
	{
		int e=c+d;
		return e;
	}
}
