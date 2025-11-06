package page;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class Loginpage {
	
	WebDriver d;
	By user=By.xpath("//div[@id='email']/div/input");
	By pass=By.xpath("//div[@id='password']/div/div/input");
	By loginbutton=By.xpath("//div[@class='login-form_loginFormActions__w2YX5']/button");
	
	public Loginpage(WebDriver d)
	{
		this.d=d;
	}
	
	public void credentails(String u, String p)
	{
		Actions act=new Actions(d);
		act.keyDown(d.findElement(user),Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL);
		act.sendKeys(Keys.DELETE);
		act.keyDown(d.findElement(pass),Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL);
		act.sendKeys(Keys.DELETE);
		act.perform();
		d.findElement(user).sendKeys(u);
		d.findElement(pass).sendKeys(p);
		d.findElement(loginbutton).click();
		
	}

}
