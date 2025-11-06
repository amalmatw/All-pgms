package abcd;

import java.util.Scanner;

public class Oddoreven {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Enter a number");
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		
		if(a%2==0)
		{
			System.out.println(a+ "<-- is an even number");
		}
		else
		{
			System.out.println(a+"<--is an odd number");
		}

	}

}
