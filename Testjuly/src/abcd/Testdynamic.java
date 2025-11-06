package abcd;

import java.util.Scanner;

public class Testdynamic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter a number");
		int a=sc.nextInt();
		
		System.out.println("Enter full name");
		String b=sc.nextLine();
		sc.nextLine();
		System.out.println("Enter your place");
		String c=sc.next();
		
		System.out.println("Entered number is "+a);
		System.out.println("Entered full name is "+b);
		System.out.println("Entered place is "+c);
		

	}

}
