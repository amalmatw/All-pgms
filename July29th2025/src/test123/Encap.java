package test123;

public class Encap {

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		A123 ss=new A123();
		ss.setName("Tom");
		System.out.println(ss.getName());
		
	

	}
	
	

	

	

}

class A123
{
	

	private String name;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	
}