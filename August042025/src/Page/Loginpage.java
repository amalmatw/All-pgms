package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class Loginpage {
	
	WebDriver d;
	By user=By.name("email");
	By pass=By.name("password");
	By Signin=By.xpath("//button[@type='button']");
	
	public Loginpage(WebDriver d)
	{
		this.d=d;
	}
	
	public void signin(String username, String password)
	{
		Actions act=new Actions(d);
		act.keyDown(d.findElement(user), Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL);
		act.sendKeys(Keys.DELETE);
		act.keyDown(d.findElement(pass), Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL);
		act.sendKeys(Keys.DELETE);
		act.perform();
		d.findElement(user).sendKeys(username);
		d.findElement(pass).sendKeys(password);
		d.findElement(Signin).click();
	}

}
