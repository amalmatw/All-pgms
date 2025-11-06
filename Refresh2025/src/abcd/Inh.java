package abcd;

public class Inh {

	int a=10;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		b B=new b();
		B.print();

	}

}
class b extends Inh
{
public void print()
{
	System.out.println(a);
}
	
}