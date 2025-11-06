package TestClass;

import java.time.Duration;
import org.testng.annotations.Test;
import PageClass.Danticontact;
import PageClass.Dantilogin;
import Utility.Excelhandler;


public class Dantitest extends Base
{
	
	@Test (priority=1)
	public void login()
	{
	d.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	Dantilogin dn=new Dantilogin(d);
	dn.Login();
	dn.Otpv();
	
    // Danticontact dc=new Danticontact(d);
	//dc.contacts();
	}
	
	

}
