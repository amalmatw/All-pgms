package pgms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Assertions {

	WebDriver d;
	
	@BeforeTest
	public void browser()
	{
		WebDriverManager.chromedriver().setup();
		ChromeOptions c=new ChromeOptions();
		c.addArguments("--remote-allow-origins=*");
		c.addArguments("--disable-notifications");
		d=new ChromeDriver(c);
	}
	
	@BeforeMethod
	public void url()
	{
		d.get("https://www.justdial.com/");
		d.manage().window().maximize();
		
	}
	
	@Test
	public void test()
	{
		//String s=d.getTitle();
		
		//Assert.assertNotEquals(s, "Foogle", "Sorry");
		/*WebElement w=d.findElement(By.xpath("//*[@id=\"__next\"]/main/div/main/div/div/div[1]/div[2]/div/form/div[4]/div/button"));
		
		Assert.assertFalse(w.isEnabled());*/
	}
}
