package abcd;

import java.util.Scanner;

public class Reversenum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Enter a number");
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int s=0;
		while(a>0)
		{
			int r=a%10;
			s=s*10+r;
			System.out.println(s);
			a=a/10;
		}

	}

}
