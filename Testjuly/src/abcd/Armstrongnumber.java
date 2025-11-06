package abcd;

import java.util.Scanner;

public class Armstrongnumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a 3 digit number");
		int a=sc.nextInt();
		
		int temp=a;
		int sum=0;
		
		while(a>0)
		{
			int b=a%10;
			
			sum=sum+b*b*b;
			
			a=a/10;
		}
		System.out.println(sum);
		
		if(sum==temp)
		{
			System.out.println("Armstrong number");
		}
		else
		{
			System.out.println("Not an armstrong number");
		}

	}

}
