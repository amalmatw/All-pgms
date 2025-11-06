package rough;
interface A
{
	int a=20, b=5;
	public void add();
	
}
interface B extends A
{
	public void sub();
}
public class ItoI implements B{

	@Override
	public void add()
	{
		int sum=a+b;
		System.out.println("sum ="+sum);
	}
	@Override
	public void sub()
	{
		int sub=a-b;
		System.out.println("sub ="+sub);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//A t=new ItoI();
		ItoI v=new ItoI();
		B u=new ItoI();
		u.add();
		u.sub();
		v.add();
		v.sub();
		

	}

}
