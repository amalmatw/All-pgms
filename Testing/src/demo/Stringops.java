package demo;

public class Stringops {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String a="Hi";
		String b="Hello";
		String c="hi";
		String d="Hi";
		String e=new String("Hi");
		
		//concate
		System.out.println(a+b);
		System.out.println(a.concat(c));
		System.out.println(1+1+"Hii"+2+3);
		
		//Comparison
		
		System.out.println(a.equals(c));
		System.out.println(a.equalsIgnoreCase(c));
		
		System.out.println(a==e);
		
		//CharAt
		System.out.println(b.charAt(1));
		
		//contains
		System.out.println(b.contains("e"));
		//toupper
		
		System.out.println(c.toUpperCase());
		
		//tolower
		System.out.println(d.toLowerCase());
		
		//endswith
		System.out.println(b.endsWith("o"));
		
		//length
		System.out.println(b.length());
		
		//split
		String f=" Hello Hi How are you? ";
		
		String g[]=f.split(" ");
		
		for(String h:g)
		{
			System.out.println(h);
		}
		//tocharArray
		
		char h[]=f.toCharArray();
		for(char i:h)
		{
			System.out.println(i);
		}
		//substring
		System.out.println(f.substring(1,4));
		
		//trim
		System.out.println(f);
		System.out.println(f.trim());

	}

}
