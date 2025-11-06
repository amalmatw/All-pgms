package rough;

import java.util.Scanner;

public class Mm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the age of the person");
		int dage=18;
		int age=sc.nextInt();
		
		if(age>=dage)
		{
			System.out.println("Major");
		}
		else
		{
			System.out.println("Minor");
		}

	}

}
