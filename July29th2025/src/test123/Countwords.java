package test123;

import java.util.Scanner;

public class Countwords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Countwords cw=new Countwords();
		int co=cw.counter();
		System.out.println("count ="+co);

	}
	
	public int counter()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a sentence");
		String line=sc.nextLine();
		int count =0;
		String words[]=line.split(" ");
		
		for(String w:words)
		{
			count=count+1;
		}
		return count;
	}

}
