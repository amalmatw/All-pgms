package test29;

import java.util.Scanner;

public class Switchs {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the required option");
		int n=sc.nextInt();
		
		switch(n)
		{
		case 1: System.out.println("Sunday");
		break;
		case 2: System.out.println("Monday");
		break;
		case 3: System.out.println("Tuesday");
		break;
		default: System.out.println("Invalid entry");
		break;
		}

	}

}
