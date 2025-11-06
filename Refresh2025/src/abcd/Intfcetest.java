package abcd;

public class Intfcetest  {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Tv t=new Tv();
//		t.disp1();
//		t.disp2();
		smartTvremote sm=new Tv();
		sm.disp1();
		tvremote tvr=new Tv();
		tvr.disp1();
		tvr.disp2();
		tvr.disp3();
		
		tvremote ts=new Vcr();
		ts.disp1();
		ts.disp2();
		ts.disp3();

	}

}
interface smartTvremote
{
	public void disp1();
}
interface tvremote extends smartTvremote
{
	public void disp2();
	default void disp3()
	{
		System.out.println("yoyo");
	}
}
class Tv implements tvremote
{
	@Override
	public void disp2()
	{
		System.out.println("Hi");
	}
	
	@Override
	public void disp1()
	{
		System.out.println("hello");
	}
	

}
class Vcr implements tvremote
{
	@Override
	public void disp2()
	{
		System.out.println("abc");
	}
	
	@Override
	public void disp1()
	{
		System.out.println("efg");
	}
}