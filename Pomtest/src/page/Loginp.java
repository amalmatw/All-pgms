package page;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import utilities.Excelhandler;

public class Loginp {
	
	WebDriver d;
	 By id=By.xpath("//div[@class='float-label_floatLabel__hDQlE undefined']/input[1]");
	 By password=By.name("password");
	 By signin=By.xpath("//button[@type='button']");
	 
	 public Loginp(WebDriver d)
	 {
		 this.d=d;
	 }
	 
	 public void login(String user, String pass) throws Exception 
	 {
		// System.out.println(d.getTitle());
		 
		 Actions act=new Actions(d);
		 act.keyDown(d.findElement(id), Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL);
		 act.keyDown(d.findElement(id),Keys.DELETE).keyUp(Keys.DELETE);
		 act.keyDown(d.findElement(password), Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL);
		 act.keyDown(d.findElement(password),Keys.DELETE).keyUp(Keys.DELETE);
		 act.perform();
		 d.findElement(id).sendKeys(user);
		 d.findElement(password).sendKeys(pass);
		 d.findElement(signin).click();
		 Thread.sleep(5000);
		 if(d.getPageSource().contains("Verify OTP"))
		 {
			 System.out.println("Success ");
			 
		 }
		 else
		 {
			 System.out.println("Failed");
		 }
		 
		 
		 
		 }
	 
	 public boolean resultverifcation()
	 {
		 return d.getPageSource().contains("Verify OTP");
	 }
	 

}
