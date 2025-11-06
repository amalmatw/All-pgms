package test29;

import java.util.Scanner;

public class Vowerlcount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string");
		String st=sc.nextLine();
		int count=0;
		char ct[]=st.toCharArray();
		
		for(char c:ct)
		{
			if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u')
			{
				count=count+1;
			}
		}
		
		System.out.println(count);

	}

}
