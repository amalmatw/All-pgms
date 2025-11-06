package test123;

public class Duplicateavoid {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String work="Thiiis iiiis me";
		StringBuilder sb=new StringBuilder();
		char alpha[]=work.toCharArray();
		char prev='\0';
		
		for(char al:alpha)
		{
			char cur=al;
			if(cur!=prev )
			{
				sb.append(cur);
			}
			prev=cur;
			
		}
		
		System.out.println(sb.toString());

	}

}
