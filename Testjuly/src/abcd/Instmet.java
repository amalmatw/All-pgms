package abcd;

import java.util.Scanner;

public class Instmet {

	int a,b;
	int sum=0;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter 2 numbers");
		int c=sc.nextInt();
		int d=sc.nextInt();
		
		Instmet I=new Instmet();
		I.getvalue(c,d);
		I.dispvalue();
		

	}
	
	public void getvalue(int c, int d)
	{
		a=c;
		b=d;
		
	}
	public void dispvalue()
	{
		sum=a+b;
		System.out.println("Sum="+sum);
	}

}
