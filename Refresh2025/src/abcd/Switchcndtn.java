package abcd;

import java.util.Scanner;

public class Switchcndtn {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Please enter 2 numbers");
		Scanner sc=new Scanner(System.in);
		float a=sc.nextInt();
		float b=sc.nextInt();
		float c=0;
		System.out.println("Please select a required matrix operation-->1.add, 2.sub, 3.Mul, 4.div ");
		int o=sc.nextInt();
		switch(o)
		{
		case 1: 
			c=a+b;
			System.out.println("Sum ="+c);
			break;
			
		case 2:
			c=a-b;
			System.out.println("Substration ="+c);
			break;
			
		case 3:
			c=a*b;
			System.out.println("Multiplication ="+c);
			break;
						
		case 4:
			c=a/b;
			System.out.println("Div ="+c);
			break;
			
			default: System.out.println("Please enter a valid option");
			break;
			
		}
		

	}

}
