package ref;

import java.util.Scanner;

public class Pgmoops2 {

	int roll;
	String name;
	
	public Pgmoops2(int roll, String name)
	{
		this.roll=roll;
		this.name=name;
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner(System.in);
System.out.println("Enter roll & name");
Pgmoops2 p=new Pgmoops2(sc.nextInt(),sc.next());
System.out.println("Enter roll & name");
Pgmoops2 p1=new Pgmoops2(sc.nextInt(),sc.next());
		p.print();
		p1.print();
	}
	public void print()
	{
		System.out.println("Roll="+roll);
		System.out.println("Name ="+name);
	}
	

}
