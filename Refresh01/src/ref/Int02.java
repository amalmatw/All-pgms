package ref;

interface One
{
	int a=10;int b=5;
	public void sum();
}
interface Two extends One
{
	public void sub();
}
public class Int02 implements Two{

	@Override
	public void sum()
	{
		int sum=0;
		sum=a+b;
		System.out.println("Sum="+sum);
	}
	
	@Override
	public void sub()
	{
		int sub=0;
		sub=a-b;
		System.out.println("Sub="+sub);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		One o=new Int02();
		Two t=new Int02();
	//	o.sum();
		t.sub();
		t.sum();
		

	}

}
