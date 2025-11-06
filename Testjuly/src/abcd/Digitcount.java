package abcd;

import java.util.Scanner;

public class Digitcount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		
		int a=sc.nextInt();
		int count=0;
		int sum=0;
		
		while(a>0)
		{
			int b=a%10;
			sum=sum*10+b;
			a=a/10;
			count=count+1;
		}
		
		System.out.println("Digit count "+count);
		System.out.println("Reverse"+sum);

	}

}
