package abcd;

public class Strops {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String a="hi";
		String b="hello";
		String c="HI";
		String d="hi";
		String e="hello how are you?";
		String g=" Hello ";
		
		
		
		//concatenation
		
		System.out.println(a+b);
		System.out.println(1+1+a+b+1+1);
		System.out.println(a.concat(b));
		
		//comparison
		
		System.out.println(a.equals(b));
		System.out.println(a==d);
		System.out.println(a.equalsIgnoreCase(c));
		
		//charAt
		System.out.println(b.charAt(3));
		
		//contains
		System.out.println(b.contains("e"));
		
		//to uppercase
		System.out.println(a.toUpperCase());
		System.out.println(c.toLowerCase());
		
		//endswith
		System.out.println(b.endsWith("o"));
		
		//startswith
		System.out.println(b.startsWith("h"));
		
		//length
		System.out.println(b.length());
		
		//split
		
		String abs[]=e.split(" ");
		
		for(String f:abs)
		{
			System.out.println(f);
		}
		
		//tochar Array
		
		char afc[]=e.toCharArray();
		
		for(char s:afc)
		{
			System.out.println(s);
		}
		
		//substring
		
		System.out.println(e.substring(2, 7));
		
		//trim
		System.out.println(g);
		System.out.println(g.trim());
		

	}

}
