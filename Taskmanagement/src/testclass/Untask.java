package testclass;

import java.time.Duration;




import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;

import org.testng.annotations.Test;


import pageclass.Dashpage;
import pageclass.Loginpage;
import pageclass.Signup;
import utility.Excelhandler;

public class Untask extends Baseclass{

	
	
	@BeforeMethod
	public void url()
	{
		d.get("https://qa.manage.untask.techfriar.xyz/login");
		d.manage().window().maximize();
	}
	
	@Test (enabled=false)
	public void signuptest() 
	{
		
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		String xt="C:\\automation\\signup.xlsx";
		String sheet1="Sheet1";
		Signup ss=new Signup(d);
		int count=Excelhandler.lastrowcount(xt, sheet1);
		
		for(int i=1;i<=count;i++)
		{
			ss.lclick();
			String name=Excelhandler.read(xt, sheet1, i,0);
			String mailid=Excelhandler.read(xt, sheet1, i, 1);
			String company=Excelhandler.read(xt, sheet1, i, 2);
			ss.details(name, mailid, company);
			String p=Excelhandler.read(xt, sheet1, i, 3);
			System.out.println(p);
			String cp=Excelhandler.read(xt, sheet1, i, 4);
			System.out.println(cp);
			ss.setpass(p, cp);
		}
		
//		s.details("Bony", "bony@123.com", "Wipro");
//		s.setpass("Admin123,..", "Admin123,..");
	}
	
	@Test ()
	public void logintest()
	{
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String xl="C:\\automation\\checkdata.xlsx";
		String sh="Sheet1";
		 Loginpage l=new Loginpage(d);
		int lrc=Excelhandler.lastrowcount(xl, sh);
		
		for(int i=1;i<=lrc;i++)
		{
		  String user=Excelhandler.read(xl, sh, i, 0);
		  System.out.println("user name:"+user);
		  String pass=Excelhandler.read(xl, sh, i, 1);
		  System.out.println("password :"+pass);
		 
			
		  l.filldetails(user,pass);
		}
	
	}
	
	@Test //(enabled=false)
	public void welcomewindow()
	{
	Loginpage l=new Loginpage(d);
	l.filldetails("raj@123.com","Admin123,..");
	d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Dashpage w=new Dashpage(d);
		w.firstwindow();
	}
	@AfterTest
	public void close()
	{
	//	d.close();
	}
}
