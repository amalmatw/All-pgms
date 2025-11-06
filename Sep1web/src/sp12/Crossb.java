package sp12;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Crossb {
	
	WebDriver d;
	
	@Parameters({"browser"})
	@BeforeTest
	public void setup(String browser)
	{
		if(browser.equals("chrome"))
		{
			WebDriverManager.chromedriver().setup();
			ChromeOptions c=new ChromeOptions();
			c.addArguments("--remote-allow-origins=*");
			d=new ChromeDriver(c);
		}
	
		else
		{
			WebDriverManager.firefoxdriver().setup();
			d=new FirefoxDriver(); 
		}
		
	}
	
	@BeforeMethod
	public void url()
	{
		d.get("https://staging.danti.search.techfriar.xyz/login");
		d.manage().window().maximize();
	}
	
	@Test
	public void login()
	{
		d.findElement(By.xpath("//div[@id='email']/div/input")).sendKeys("rocky@email.com");
		d.findElement(By.xpath("//div[@id='password']/div/div/input")).sendKeys("Admin123,.");
		d.findElement(By.xpath("//div[@class='login-form_loginFormActions__w2YX5']/button")).click();
	}
	
	@AfterMethod
	public void report()
	{
		System.out.println("upcoming report");
	}
	
	@AfterTest
	public void end()
	{
		d.close();
	}
	

}
