package new01;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Test01 {
	WebDriver d;
	
	@BeforeTest
	public void setup()
	{
		WebDriverManager.chromedriver().setup();
		ChromeOptions c=new ChromeOptions();
		c.addArguments("--remote-allow-origins=*");
		d=new ChromeDriver(c);
	}
	
	@BeforeMethod
	public void url()
	{
		d.get("https://www.tests.com/login");
		d.manage().window().maximize();
	}
	
	@Test
	public void test1()
	{
		d.findElement(By.id("Email")).sendKeys("abcd@email.com");
		d.findElement(By.id("pw")).sendKeys("hello123");
		d.findElement(By.name("Login")).click();
		
		String expmessage ="Passing the reCAPTCHA check is required.";
		
		String actmessage=d.findElement(By.xpath("//label[contains(text(),'Passing the reCAPTCHA check is required.')]")).getText();
		
		if(expmessage.equalsIgnoreCase(actmessage))	
				{
			System.out.println("Expected error message displayed");
				}
	}
	
	@AfterTest
	public void terminate()
	{
		d.close();
	}
	
	
}
