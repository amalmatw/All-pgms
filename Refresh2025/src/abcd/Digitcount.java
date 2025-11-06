package abcd;

import java.util.Scanner;

public class Digitcount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("Enter a number");
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int count=0;
		while(a>0)
		{
			a=a/10;
			count++;
		}
		System.out.println(count);
		
	}

}
