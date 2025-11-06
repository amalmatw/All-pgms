package rough;
abstract class B1
{
	abstract public void disp();
	public void print()
	{
		System.out.println("Hi");
	}
	
}

class c1 extends B1
{
	@Override
	public void disp()
	{
		System.out.println("Hello");
	}
}
public class Abs {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		c1 d=new c1();
		d.disp();

	}

}
