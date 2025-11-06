package demo;

import java.util.Scanner;

public class Wordcount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		String a=sc.nextLine();
		
		int count=0;
		
		String b[]=a.split(" ");
		
		for(String c:b)
		{
			System.out.println(c);
			count=count+1;
			
		}
		System.out.println(count);

	}

}
