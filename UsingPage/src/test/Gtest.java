package test;

import org.testng.annotations.Test;

import page.Gpage;

public class Gtest extends Base {
		
	@Test
	public void test01()
	{
		Gpage g=new Gpage(d);
		g.logpage("info@danti.com", "Admin123,.", 1,2,3,4);
	}

}
