package test123;

public class Stringoperation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s1="Hello";
		String s2="hello";
		String s3="Hello";
		String s4="hi";
		String s5="Hello how are you ?";
		String s6="  Hi  ";
		
		System.out.println(s1.equals(s2));
		System.out.println(s1.equals(s3));
		System.out.println(s1.equalsIgnoreCase(s2));
		
		System.out.println(1+1+s1+s2+1+1);
		System.out.println(s1.concat(s4));
		
		System.out.println(s1.contains("o"));
		
		System.out.println(s2.toUpperCase());
		System.out.println(s1.toLowerCase());
		
		System.out.println(s1.charAt(1));
		
		System.out.println(s1.endsWith("l"));
		System.out.println(s1.startsWith("h"));
		System.out.println(s1.startsWith("H"));
		
		System.out.println(s5.length());
		
		String value[]=s5.split(" ");
		
		for(String v:value)
		{
			System.out.println(v);
		}
		
		char tt[]=s5.toCharArray();
		
		for(char ttt:tt)
		{
		System.out.println(ttt);
		}
		
		System.out.println(s5.substring(2, 6));
		
		System.out.println(s6);
		System.out.println(s6.trim());

	}

}
