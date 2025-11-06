package demo;

import java.util.Scanner;

public class Instanceusingobj {

	String name;
	
	public Instanceusingobj(String na)
	{
		name=na;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter name");
		
		Instanceusingobj b=new Instanceusingobj(sc.next());
//		b.name="John";
//		
//		b.display();
		
	
		//b.getvalue(sc.next());
		b.display();
		

	}
	
	public void display()
	{
		System.out.println(name);
	}
	
//	public void getvalue(String name)
//	{
//		this.name=name;
//	}

}
