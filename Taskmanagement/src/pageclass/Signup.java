package pageclass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Signup {

	WebDriver d;
	
	By slink= By.xpath("//*[contains(text(),'Sign Up')]");
	By sname=By.name("name");
	By smail=By.name("emailID");
	By sorg=By.name("organization");
	By sbut=By.xpath("//*[@id=\"__next\"]/div/button");
	By pass=By.name("password");
	By cpass=By.xpath("//*[@id=\"cpassword\"]");
	By acc=By.xpath("//*[@id=\"__next\"]/div/button");
	
	public Signup(WebDriver d)
	{
		this.d=d;
	}
	
	public void lclick()
	{
		d.findElement(slink).click();
	}
	public void details(String n, String m, String o)
	{
		d.findElement(sname).sendKeys(n);
		d.findElement(smail).sendKeys(m);
		d.findElement(sorg).sendKeys(o);
		d.findElement(sbut).click();
	}
	public void setpass(String p,String cp)
	{
		d.findElement(pass).sendKeys(p);
		d.findElement(cpass).sendKeys(cp);
		d.findElement(acc).click();
	}
}
