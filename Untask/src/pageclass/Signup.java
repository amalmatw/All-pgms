package pageclass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Signup {
	
	WebDriver d;
	
	By slink=By.xpath("//a[@href='/signup']");
	By name=By.name("name");
	By mail=By.name("emailID");
	By org=By.name("organization");
	By button1=By.xpath("//*[contains(text(),'Set a password')]");
	By pass=By.name("password");
	By cpass=By.name("cpassword");
	By button2=By.xpath("//*[contains(text(),'Create my account')]");
	
	public Signup(WebDriver d)
	{
		this.d=d;
	}
	
	public void details1()
	{
		d.findElement(slink).click();
		d.findElement(name).clear();
		d.findElement(name).sendKeys("jobin");
		d.findElement(mail).clear();
		d.findElement(mail).sendKeys("jobin@123.com");
		d.findElement(org).clear();
		d.findElement(org).sendKeys("woodlands");
		d.findElement(button1).click();
	}
	
	public void details2()
	{
		d.findElement(pass).clear();
		d.findElement(pass).sendKeys("Admin123,..");
		d.findElement(cpass).clear();
		d.findElement(cpass).sendKeys("Admin123,..");
		d.findElement(button2).click();
	}

}
