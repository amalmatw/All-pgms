package rough;

import java.util.Scanner;

public class Stringcomp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner Sc=new Scanner(System.in);
		System.out.println("Enter 1st and 2nd string");
		String a=Sc.nextLine();
		String b=Sc.nextLine();
		
		if(a.equalsIgnoreCase(b))
		{
			System.out.println("Same");
		}
		else
		{
			System.out.println("different");
		}

	}

}
