package rough;

import java.util.Scanner;

public class Wordc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Wordc w=new Wordc();
		
		System.out.println("Word count = "+w.counnt());

	}
	public int counnt()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a word");
		String a=sc.nextLine();
		int count=0;
		String al[]=a.split(" ");
		for(String b:al)
		{
			System.out.println(b);
			count=count+1;
		}
		
		return count;
		
	}

}
