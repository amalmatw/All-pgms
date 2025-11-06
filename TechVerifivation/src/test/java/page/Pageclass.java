package page;

import java.time.Duration;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import utils.Excelhadler;

public class Pageclass {
	
	WebDriver d;
	By seacrhfield=By.name("q");
	By emailid=By.name("email");
	By password=By.name("password");
	By button=By.xpath("//*[@type='button']");
	
	public Pageclass(WebDriver d)
	{
		this.d=d;
	}
	
	public void vrfy()
	{
		String act=d.getTitle();
		String exp="Danti";
		Assert.assertEquals(act, exp);
		
	}
	
	public String logn(String username,String pass) throws Exception
	{
		
		d.findElement(emailid).sendKeys(username);
		d.findElement(password).sendKeys(pass);
		d.findElement(button).click();
		Thread.sleep(5000);
		
		if(d.getPageSource().contains("Verify OTP"))
		{
			System.out.println("Correct credentials");
			
			String Result="Pass";
			
			return Result;
		}
		else
		{
			System.out.println("Wrong creddentails");
			
			String Result="Fail";
			return Result;
		}
		
		

	}
	
	

}
