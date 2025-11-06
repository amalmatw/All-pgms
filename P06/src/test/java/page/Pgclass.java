package page;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

public class Pgclass {
	
	WebDriver d;
	By email=By.name("email");
	By passcode=By.name("password");
  	By button=By.xpath("//div[@class='views_loginFormInner__EKbuY']/button");
	
  	public Pgclass(WebDriver d)
	{
		this.d=d;
	}
	
	public void titleverification()
	{
		String exp="Danti";
		String act=d.getTitle();
		Assert.assertTrue(exp.equals(act));
	}
	
	public void login (String user, String pass) throws Exception
	{
		
		Actions act=new Actions(d);
		
		act.keyDown(d.findElement(email),Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL);
		act.keyDown(d.findElement(email),Keys.DELETE).keyUp(Keys.DELETE);
		act.keyDown(d.findElement(passcode),Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL);
		act.keyDown(d.findElement(passcode),Keys.DELETE).keyUp(Keys.DELETE);
		act.perform();
		
		d.findElement(email).sendKeys(user);
		d.findElement(passcode).sendKeys(pass);
		d.findElement(button).click();
	   Thread.sleep(3000);
	   
	   
	}
	public boolean resultverify()
	{
		return d.getPageSource().contains("Verify OTP");
	}


		
	}


