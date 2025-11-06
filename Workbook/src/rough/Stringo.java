package rough;

public class Stringo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String a="John";
		String b="Honai";
		String c="John";
		String d="john";
		String e=" Hi my name is amal ";
	//concat	
		System.out.println(a+b);
		System.out.println(1+2+a+b+2+3);
		System.out.println(a.concat(b));
		//comparison
		System.out.println(a.equals(c));
		System.out.println(a.equals(d));
		System.out.println(a==c);
		System.out.println(a==d);
		//Charat
		System.out.println(a.charAt(2));
		//equalsignorececase
		System.out.println(a.equalsIgnoreCase(c));
		System.out.println(a.equalsIgnoreCase(d));
		//contains method
		System.out.println(e.contains("name"));
		System.out.println(e.contains(" "));
		System.out.println(e.contains("john"));
		//toUpperCase method
		System.out.println(d.toUpperCase());
		System.out.println(a.toLowerCase());
		//endswith method
		System.out.println(a.endsWith("n"));
		System.out.println(a.endsWith("e"));
		System.out.println(a.startsWith("f"));
		System.out.println(a.startsWith("j"));
		System.out.println(a.startsWith("J"));
		//Length method
		System.out.println(a.length());
		//split method
		String words[]=e.split(" ");
		
		for(String w:words)
		{
		System.out.println(w);
		
		}
		//toChar Array
		char alp[]=e.toCharArray();
		for(char al:alp)
		{
			System.out.println(al);
		}
		//substring
		System.out.println(b.substring(1, 4));
		//trim method
		System.out.println(e.trim());
	}

}
