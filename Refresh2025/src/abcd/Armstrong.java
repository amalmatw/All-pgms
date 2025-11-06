package abcd;

import java.util.Scanner;

public class Armstrong {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter a number");
		Scanner sc=new Scanner(System.in);
		
		int a=sc.nextInt();
		int temp=a;
		int sum=0;
		
		while(temp>0)
		{
		int r=temp%10;
			sum=sum+r*r*r;
			System.out.println(sum);
			temp=temp/10;
			
				
		}
		if(a==sum)
		{
			System.out.println("Yes");

	}else
	{
		System.out.println("Not");
	}
	}

}
