package ref;

abstract class A
{
	abstract public void disp();
	
	public void show()
	{
		System.out.println("Hi");
	}
		
	
}

class B extends A
{
	@Override
	public void disp()
	{
		System.out.println("hello mr");
	}
}
public class Pgmabstract {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		B n=new B();
		n.disp();
		n.show();
		

	}

}
