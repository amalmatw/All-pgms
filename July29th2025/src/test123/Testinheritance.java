package test123;

public class Testinheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		B bb=new B();
		bb.print2();
		bb.print1();
		bb.f;
		//bb.g;

	}

}

class A
{
	int f=2;
	
	public void print1()
	{
		System.out.println("Hello");
	}
	
}
class B extends A
{
	int g=5;
	public void print2()
	{
		System.out.println("Hii");
	}
}