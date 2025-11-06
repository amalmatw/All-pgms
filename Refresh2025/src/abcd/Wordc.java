package abcd;

import java.util.Scanner;

public class Wordc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Enter a string");
		Scanner sc=new Scanner(System.in);
		String a=sc.nextLine();
		int count=0;
		
//		int l=a.length();
//		System.out.println(l);
//		System.out.println(a);
		
		String v[]=a.split(" ");
		for(String w:v)
		{
			System.out.println(w);
			count=count+1;
			
		}
		System.out.println(count);

	}

}
