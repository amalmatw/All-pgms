package testclass;

import java.time.Duration;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pageclass.Home;
import pageclass.Login;
import pageclass.Signup;

public class Execution extends Baseclass
{
	@BeforeMethod
	public void urlload()
	{
		d.get("https://qa.manage.untask.techfriar.xyz/login");
		d.manage().window().maximize();
	}
	
	@Test (priority =1, enabled=false)
	public void signup()
	{
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		Signup s=new Signup(d);
		
		s.details1();
		s.details2();
	}
	
	@Test (priority=2, enabled=false)
	public void login()
	{
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		Login l=new Login(d);
		l.log();
	}
	
	@Test (priority=3, enabled=true)
	public void Ehome() 
	{
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		Login l=new Login(d);
		l.log();
		Home h=new Home(d);
	//	h.window();
	//	h.settings();
		//h.mailverification();
		//h.freetrail();
	//	h.activate(); 
	//	h.paymentmethod();
		h.contactus();
	}
	

}
