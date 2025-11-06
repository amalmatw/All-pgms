package test123;

public class Intfce {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	A12 aa=new A12();
	aa.sub();
	aa.sum();
	
//	I1 ob1=new A12();
//	ob1.sum();
	
	I2 ob2=new A12();
	ob2.sub();
	ob2.sum();

	}

}
interface I1
{
	int a=30;
	public void sum();
}
interface I2 extends I1
{
	public void sub();
}
class A12 implements I2
{
	int b=10;
	int sum=0;

	@Override
	public void sub() {
		// TODO Auto-generated method stub
		sum=a-b;
		System.out.println(sum);
		
	}

	@Override
	public void sum() {
		// TODO Auto-generated method stub
		sum=a+b;
		System.out.println(sum);
		
	}
	
}
