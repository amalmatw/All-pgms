package ref;

public class Pgmoops {

	int roll;
	String name;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Pgmoops p=new Pgmoops();
		p.roll=3;
		p.name="tony";
		p.details();

	}
	
	public void details()
	{
		System.out.println("Roll no:"+roll);
		System.out.println("Name :"+name);
	}


}
