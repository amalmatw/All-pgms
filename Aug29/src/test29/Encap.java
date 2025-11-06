package test29;

public class Encap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		A aa=new A();
		aa.sum();
	
		

	}

}

class A
{
	private int a=5; private int b=6;
	private int sum=0;
	
	public void sum()
	{
		sum=a+b;
		System.out.println(sum);
	}

	public int getA() {
		return a;
	}

	public void setA(int a) {
		this.a = a;
	}

	public int getB() {
		return b;
	}

	public void setB(int b) {
		this.b = b;
	}

	public int getSum() {
		return sum;
	}

	public void setSum(int sum) {
		this.sum = sum;
	}


	

	
}