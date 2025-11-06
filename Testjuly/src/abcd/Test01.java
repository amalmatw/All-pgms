package abcd;

import java.util.Scanner;

public class Test01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//sum of 2 numbers
		int a,b;
		int sum=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 2 numbers");
		a=sc.nextInt();
		b=sc.nextInt();
		sum=a+b;
		
		System.out.println("Sum of 2 numbers : "+a+" & "+b+" is "+(++sum));
		Test02 tt=new Test02();
		tt.disp();
		Test03.print();

	}

}

class Test02
{
	public void disp()
	{
		System.out.println("Hello");
	}
}
class Test03
{
	public static void print()
	{
		System.out.println("Hoii");
	}
}
