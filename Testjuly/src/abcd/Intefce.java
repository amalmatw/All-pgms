package abcd;
interface I1
{
	public void s1();
	public void s2();
	default void s3()
	{
		System.out.println("only 1");
	}
	
}

interface I2
{
	public void f1();
}

class A1 implements I1, I2
{
	@Override
	public void s1()
	{
		System.out.println("hello");
	}
	@Override
	public void s2()
	{
		System.out.println("hii");
	}
	@Override
	public void s3()
	{
		System.out.println("hey");
	}
	
	@Override
	public void f1()
	{
		System.out.println("ccccc");
	}


}
class B1 implements I1
{
	@Override
	public void s1()
	{
		System.out.println("hello2");
	}
	@Override
	public void s2()
	{
		System.out.println("hii2");
	}
}
public class Intefce {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		I1 d=new A1();
		d.s1();
		d.s2();
		d.s3();
		I2 d2=new A1();
		d2.f1();
		I1 d1=new B1();
		d1.s1();
		d1.s2();
		d1.s3();

	}
	
	
}
