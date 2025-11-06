package abcd;

public class Sbi extends Rbi
{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Sbi s=new Sbi();
		s.disp();
		
		

	}
	@Override
	public void disp()
	{
		System.out.println("heyyy01");
		super.disp();
	}

}

class Rbi
{
	public void disp()
	{
		System.out.println("heyyy");
	}
}
