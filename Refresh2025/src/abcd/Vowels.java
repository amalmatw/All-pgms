package abcd;

import java.util.Scanner;

public class Vowels {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("Enter a string");
		Scanner sc=new Scanner(System.in);
		
		String a=sc.nextLine();
		int count=0;
		char b[]=a.toCharArray();
		
		for(char c:b)
		{
			if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u')
			{
				count++;
			}
		}
		System.out.println(count);
	}

}
