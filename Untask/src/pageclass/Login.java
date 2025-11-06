package pageclass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Login {
	
	WebDriver d;
	
	By email=By.name("emailID");
	By pass=By.name("passwordID");
	By button3=By.xpath("//span[contains(text(),'Log in')]");
	
	public Login(WebDriver d)
	{
		this.d=d;
	}
	
	public void log()
	{
		d.findElement(email).clear();
		d.findElement(email).sendKeys("jathin@123.com");
		d.findElement(pass).clear();
		d.findElement(pass).sendKeys("Admin123,..");
		d.findElement(button3).click();
		/*	String Eurl="https://qa.manage.untask.techfriar.xyz/";
		
		if(Eurl.equalsIgnoreCase(d.getCurrentUrl())) 
		{
			System.out.println("Successfully logged in");
		}
		else
		{
			System.out.println("Login not successfull");
		} */
		
	}
	

}
