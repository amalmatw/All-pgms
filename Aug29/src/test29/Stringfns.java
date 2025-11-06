package test29;

public class Stringfns {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s1="Hello";
		String s2="Hi";
		String s3="Hi";
		String s4="hi";
		String s5=" Hello ";
		String s6="hey there how are you ?";
		//concatination
		System.out.println(s1+s2);
		System.out.println(1+1+s1+s2+2+3); 
		System.out.println(s1.concat(s2));
		
		//comparison
		System.out.println(s2==s3);
		System.out.println(s2.equals(s3));
		System.out.println(s2.equals(s4));
		System.out.println(s2.equalsIgnoreCase(s4));
		System.out.println(s3==s4);
		
		//touppercase,lower
		System.out.println(s4.toUpperCase());
		System.out.println(s3.toLowerCase());
		
		//charat
		System.out.println(s1.charAt(1));
		
		//contains
		System.out.println(s1.contains("el"));
		
		//startwith
		System.out.println(s1.startsWith("i"));
		System.out.println(s1.endsWith("o"));
		
		//length
		System.out.println(s1.length());
		
		//substring
		System.out.println(s1.substring(0, 2));
		
		//trim
		System.out.println(s5);
		System.out.println(s5.trim());
		
		//tochar array
		char a[]=s1.toCharArray();
		for(char b:a)
		{
			System.out.println(b);
		}
		
		//split
		String c[]=s6.split(" ");
		for(String d:c)
		{
			System.out.println(d);
		}
		
	}

}
