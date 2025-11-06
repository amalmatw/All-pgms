package abcd;

public class Stringsop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String a="Hello";
		String b=new String("how are you?");
		String c="Hello";
		String d=new String("Hi");
		String e=new String("Hi");
		String f="  Hey ";
		
		
		//concatenate
		System.out.println(a+" "+b);
		System.out.println(a.concat(b));
		System.out.println(1+1+"hello"+4+5);
		
		//comparison
		System.out.println(a.equals(b));
		System.out.println(a.equalsIgnoreCase(c));
		System.out.println(a.equals(c));
		System.out.println(a==c);
		System.out.println(d==e);
		
		//charat method
		System.out.println(b.charAt(4));
		
		//contains
		System.out.println(b.contains("re"));
		
		//to upper case & lowercase
		System.out.println(c.toUpperCase());
		System.out.println(c.toLowerCase());
		
		//endswith & stratswith
		System.out.println(c.endsWith("o"));
		System.out.println(c.startsWith("H"));
		
		//length
		System.out.println(c.length());
		System.out.println(b.length());
		
		//split
		String v[]=b.split(" ");
		for(String w:v)
		{
			System.out.println(w);
			
		}
		
		//tochar array
		char h[]=b.toCharArray();
		for(char i:h)
		{
			System.out.println(i);
		}
		
		//substring
		System.out.println(b.substring(1, 5));
		
		//trim
		System.out.println(f);
		System.out.println(f.trim());

	}

}
