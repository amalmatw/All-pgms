package abcd;

public class Multipleinhe {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bank bk = new Bank();
		bk.sub();
		bk.sum();
		
		I1 u=new Bank();
		u.sum();
		I2 v=new Bank();
		v.sub();

	}

}
interface I1
{
	int a=10;
	public void sum();
}
interface I2
{
	public void sub();
}
class Bank implements I1,I2
{
	int b=5;
	int s=0;
	
	@Override
	public void sum()
	{
		s=a+b;
	System.out.println(s);
	}
	
	@Override
	public void sub()
	{
		s=a-b;
		System.out.println(s);
	}
	
}