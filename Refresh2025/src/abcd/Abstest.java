package abcd;

public class Abstest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		B b1=new B();
		b1.disp();
		b1.print();

	}

}

abstract class A
{
	 abstract public void disp();
	 public void print()
	 {
		 System.out.println("Hello");
	 }
	 
}
class B extends A
{
	@Override
	public void disp()
	{
		System.out.println("hiiiii");
	}
}