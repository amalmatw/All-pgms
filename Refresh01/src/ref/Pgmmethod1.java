package ref;

import java.util.Scanner;

public class Pgmmethod1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//No return type no parameter
		Pgmmethod1 p=new Pgmmethod1();
//		Scanner sc=new Scanner(System.in);
//		System.out.println("Enter 2 numbers");
//		int a=sc.nextInt();
//		int b=sc.nextInt();
//		int sum=0;
		p.add();
		

	}
	
	public void add()
	{
		int sum=0;
		int a=2,b=5;
		sum=a+b;
		System.out.println("Total="+sum);
		
	}

}
