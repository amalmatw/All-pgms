package abcd;

import java.util.Scanner;

public class Countwords {
int count=0;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string");
		String s1=sc.nextLine();
		Countwords cw=new Countwords();
		//cw.counter(s1);
		cw.vowels(s1);

	}
	
//	public void counter(String s1)
//	{
//		String words[]=s1.split(" ");
//		for(String w:words)
//		{
//			System.out.println(w);
//			count=count+1;
//		}
//		
//		System.out.println(count);
//	}
	public void vowels(String s1)
	{
		char cc[]=s1.toCharArray();
		
		for(char vw:cc)
		{
			if(vw=='a'||vw=='e'||vw=='i'||vw=='o'||vw=='u')
			{
				count=count+1;
			}
		}
		System.out.println(count);
	}

}
