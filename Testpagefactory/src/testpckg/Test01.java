package testpckg;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pagepkg.Page01;

public class Test01 extends Baseclass {
	
	@BeforeMethod
	public void url()
	{
		d.get("https://stage.admin.danti.deals.techfriar.xyz/login");
		d.manage().window().maximize();
		
	}
	
	@Test
	public void testA()
	{
		Page01 pg1=new Page01(d);
		
		String user="info@danti.com";
		String pass="Admin123,.";
		
		pg1.signup(user,pass);
	}

}
