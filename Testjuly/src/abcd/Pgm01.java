package abcd;

public class Pgm01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String a="Thiiis iis";
		System.out.println(a.length());  
		char strt=a.charAt(0);
		StringBuilder result=new StringBuilder();
		result.append(strt);
		for(int i=0;i<a.length();i++)
		{
		char cur=a.charAt(i);
			if(cur!=strt)
			{
				result.append(cur);
				strt=cur;
			}
			
		}
		System.out.println(result.toString());
	

	}

}
