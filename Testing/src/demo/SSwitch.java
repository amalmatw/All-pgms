package demo;

import java.util.Scanner;

public class SSwitch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Enter your option");
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		switch(a)
		{
		case 1:
			System.out.println("hello");
			break;
		
		case 2:
			
			
			for(int i=0;i<3;i++)
			{
				System.out.println("How are you?");
			}
			
			break;
		
		case 3:
			int i=0;
			while(i<3)
			{
			System.out.println("Haha");
			i++;
			}
			break;
			
			default:
				System.out.println("Invalid option");
		}

	}

}
