package test01;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Googlesearch {
	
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
		d.get("https://www.google.com");
		d.manage().window().maximize();
		
	}
	
	@Test
	public void test01()
	{
		//d.findElement(By.name("q")).sendKeys("Cars",Keys.ENTER);
		WebElement button=d.findElement(By.name("q"));
		button.sendKeys("cars");
		button.submit();
	}
	
	@AfterTest
	public void end()
	{
		d.close();
	}
}
