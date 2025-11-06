package demo;

import java.util.Scanner;

public class Vowelcount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		String a=sc.nextLine();
		int count=0;
		char b[]=a.toCharArray();
		
		for(char c:b)
		{
			if (c=='a'||c=='e'||c=='i'||c=='o'||c=='u')
			{
				count=count+1;
			}
		}
		System.out.println(count);

	}

}
