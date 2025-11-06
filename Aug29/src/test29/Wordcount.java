package test29;

import java.util.Scanner;

public class Wordcount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string");
		String st=sc.nextLine();
		
		int count=0;
		
		String st1[]=st.split(" ");
		
		for(String st2:st1)
		{
			System.out.println(st2);
			count=count+1;
		}
		
		System.out.println(count);

	}

}
