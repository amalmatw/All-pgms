package rough;

interface Tvremote
{
	public void tvr();
}
interface Stv extends Tvremote
{
	public void stv();
}

public class Interfce implements Tvremote {

	@Override
	public void tvr()
	{
	System.out.println("Tv01");	
	}
	
	
	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		Tvremote T1=new Interfce();
		T1.tvr();
		
		

	}

}
