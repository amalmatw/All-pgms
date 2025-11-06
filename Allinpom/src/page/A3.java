package page;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class A3 {
	
	WebDriver d;
	
	By emailid=By.name("email");
	By pass=By.name("password");
	By button=By.xpath("//*[@type='button']");
	
	public A3(WebDriver d)
	{
		this.d=d;
	}
	
	public void login(String id, String password) throws Exception
	{
		d.get("https://stage.admin.danti.deals.techfriar.xyz/login");
	d.findElement(emailid).sendKeys(id);
	d.findElement(pass).sendKeys(password);
	d.findElement(button).click();
	Thread.sleep(5000);
	boolean f=d.getPageSource().contains("Verify OTP");
	System.out.println(f);
	if(f)
	{
		System.out.println("Success");
	}
	else
	{
		System.out.println("Fail");
	}
	
	}
	
	public void titleverification()
	{
		String act=d.getTitle();
		String exp="Danti";
		
		Assert.assertEquals(act, exp);
		
	}

}
