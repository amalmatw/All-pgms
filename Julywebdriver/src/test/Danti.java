package test;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.Baseclass;
import page.Loginpage;
import util.Excelhandler;

public class Danti extends Baseclass {
	
	@BeforeMethod
	public void url()
	{
		d.get("https://stage.admin.danti.deals.techfriar.xyz/login");
		d.manage().window().maximize();
		
	}
	
	@Test
	public void test01()
	{
		Loginpage lp=new Loginpage(d);
		String path="C:\\\\Users\\\\Techfriar\\\\OneDrive\\\\Desktop\\\\New folder\\\\danti deals\\\\admin.xlsx";
		String sht="Sheet1";
		int count=Excelhandler.lstcount(path,sht);
		
		for(int i=1;i<=count;i++)
		{
		String user=Excelhandler.details(path,sht,i,1);
		String pass=Excelhandler.details(path,sht,i,2);
		lp.lop(user,pass);
		}
		
	}

}
