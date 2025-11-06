package pagepackage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Loginp {

	WebDriver d;
	
	//for login
	By mail=By.name("Login ID");
	By Nextbutton=By.xpath("//*[@id=\"__next\"]/main/div/div[2]/div/div[2]/div[2]/button");
	By password=By.name("password");
	By Loginbutton=By.xpath("//*[@id=\"__next\"]/main/div/div[2]/div/div/div[3]/button");
	By otp1=By.xpath("//*[@id=\"__next\"]/main/div/div[2]/div/div/div/div/div[1]/div[2]/div/div/input[1]");
	By otp2=By.xpath("//*[@id=\"__next\"]/main/div/div[2]/div/div/div/div/div[1]/div[2]/div/div/input[2]");
	By otp3=By.xpath("//*[@id=\"__next\"]/main/div/div[2]/div/div/div/div/div[1]/div[2]/div/div/input[3]");
	By otp4=By.xpath("//*[@id=\"__next\"]/main/div/div[2]/div/div/div/div/div[1]/div[2]/div/div/input[4]");
	By Confirmbutton=By.xpath("//*[@id=\"__next\"]/main/div/div[2]/div/div/div/div/button");
	By commonerror=By.xpath("//span[contains(text(),'mail')]");
	
	public Loginp(WebDriver d)
	{
		this.d=d;
	}
	
	public void testcase1(String user1) throws InterruptedException 
	{
		d.get("https://qa.danti.techfriar.xyz/contacts");
		
		
	
		//check whether email id field accepts correct mail to move forward
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		d.findElement(mail).clear();
		d.findElement(mail).sendKeys(user1);
		d.findElement(Nextbutton).click();
		Thread.sleep(5000);
	
		
		if(d.getPageSource().contains("mail"))
		{
			System.out.println("wrong username");
		}
		else
		{
			System.out.println("correct password");
		}
				
	}
	
	public void Login(String user2, String pass2)

	{
		
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		d.findElement(mail).clear();
		d.findElement(mail).sendKeys(user2);
		d.findElement(Nextbutton).click();
		d.findElement(password).clear();
		d.findElement(password).sendKeys(pass2);
		d.findElement(Loginbutton).click();
		d.findElement(otp1).sendKeys("1");
		d.findElement(otp2).sendKeys("2");
		d.findElement(otp3).sendKeys("3");
		d.findElement(otp4).sendKeys("4");
		d.findElement(Confirmbutton).click();
		
		
	}
	
	public void passvalidate(String user2, String pass2) throws InterruptedException
	{
		d.get("https://qa.danti.techfriar.xyz/contacts");
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		d.findElement(mail).clear();
		d.findElement(mail).sendKeys(user2);
		d.findElement(Nextbutton).click();
		d.findElement(password).clear();
		d.findElement(password).sendKeys(pass2);
		d.findElement(Loginbutton).click();
		Thread.sleep(5000);
		
		if(d.getPageSource().contains("Invalid email or password"))
		{
			System.out.println("wrong password");
		}
		else
		{
			System.out.println("valid password");
		}
	}

	
}
