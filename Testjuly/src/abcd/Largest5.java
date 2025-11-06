package abcd;

import java.util.Scanner;

public class Largest5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int a[]=new int[5];
		System.out.println("Enter 5 numbers");
		
		for(int i=0;i<5;i++)
		{
			a[i]=sc.nextInt();
		}
		int large=a[0];
		for(int b:a)
		{
						
			if(b>large)
			{
				large=b;
				
			}
			
		}
		
		System.out.println("Large="+large);

	}

}
