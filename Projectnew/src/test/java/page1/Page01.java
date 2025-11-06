package page1;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

public class Page01 {
	
	WebDriver d;
	By email=By.name("email");
	By pass=By.xpath("//input[@name='password']");
	By signin=By.xpath("//div[@class='views_loginFormInner__EKbuY']/button[1]");
	
	public Page01(WebDriver d)
	{
		this.d=d;
	}
	
	public void titlever()
	{
		String exp="Danti";
		
		String act=d.getTitle();
		
		Assert.assertTrue(exp.equals(act));
	}
	
	public void loginverification(String user, String passw)
	{
		Actions act=new Actions(d);
		act.keyDown(d.findElement(email),Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL);
		act.keyDown(d.findElement(email),Keys.DELETE).keyUp(Keys.DELETE);
		act.keyDown(d.findElement(pass),Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL);
		act.keyDown(d.findElement(pass),Keys.DELETE).keyUp(Keys.DELETE);
		act.perform();
		d.findElement(email).sendKeys(user);
		d.findElement(pass).sendKeys(passw);
		d.findElement(signin).click();
	}

}
