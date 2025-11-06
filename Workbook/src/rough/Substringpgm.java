package rough;

import java.util.Scanner;

public class Substringpgm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string");
		String a=sc.nextLine();
		System.out.println("Enter the indexes");
		int x=sc.nextInt();
		int y=sc.nextInt();
		
		System.out.println(a.substring(x, y));

	}

}
