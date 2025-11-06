package test123;

import java.util.Scanner;

public class Switchh {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter required option");
		int n=sc.nextInt();
		
		switch(n)
		{
		case 1: System.out.println("Hello");
		break;
		
		case 2: System.out.println("Hoii");
		break;
		
		case 3:System.out.println("haaa");
		break;
		
		default: System.out.println("invalid option ");
		break;
		
		}

	}

}
