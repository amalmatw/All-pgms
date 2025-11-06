package test29;

public class Inhrt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		B b=new B();
		b.print1();
		b.print2();

	}

}

class A
{
	public void print1()
	{
		System.out.println("hello");
	}
}

class B extends A
{
	public void print2()
	{
		System.out.println("Hi");
	}
}
