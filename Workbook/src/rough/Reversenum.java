package rough;

import java.util.Scanner;

public class Reversenum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int a=sc.nextInt();
		int r;
		int sum=0;
		for(int i=0;i<=(a+1);i++)
		{
			r=a%10;
			a=a/10;
			
			sum=(sum*10)+r;
		}
		
		System.out.println("reverse order="+sum);

	}

}
