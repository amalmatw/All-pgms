package rough;

import java.util.Scanner;

class School
{
	static String name;
	Scanner sc=new Scanner(System.in);

//	public void input()
//	{
//////		System.out.println(" Please enter a name");
//////		name= sc.nextLine();
////		name =" John";
//	}
	public void output()
	{
		System.out.println("The name entered is: "+name );
		
	}
}

public class Obcheck {
	
	public static void main(String args[])
	{
		School s=new School();
		School.name="raj";
		//s.input();
		s.output();
	}

}
