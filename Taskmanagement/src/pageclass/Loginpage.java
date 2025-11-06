package pageclass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Loginpage {

	WebDriver d;
	
	By lmail=By.name("emailID");
	By lpass=By.name("passwordID");
	By lbutton=By.xpath("//*[@id=\"__next\"]/div/button");
	
	public Loginpage(WebDriver d)
	{
		this.d=d;
	}
	
	public void filldetails(String user, String pass)
	{
		d.findElement(lmail).clear();
		d.findElement(lmail).sendKeys(user);
		d.findElement(lpass).clear();
		d.findElement(lpass).sendKeys(pass);
		d.findElement(lbutton).click();
	}
}
