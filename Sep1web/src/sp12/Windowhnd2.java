package sp12;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Windowhnd2 {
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
		d.get("https://demo.guru99.com/popup.php");
		d.manage().window().maximize();
	}
	
	@Test
	public void test() 
	{
	WebElement lk=d.findElement(By.xpath("//*[contains(text(),'Click Here')]"));
	String current=d.getWindowHandle();
	
	lk.click();
	Set<String> dtl=d.getWindowHandles();
	
	for(String dl:dtl)
	{
		if(!dl.equals(current))
		{
			d.switchTo().window(dl);
			System.out.println(d.getCurrentUrl());
			System.out.println(d.getTitle());
			
			d.findElement(By.name("emailid")).sendKeys("info@email.com");
			d.findElement(By.name("btnLogin")).click();
			
			
		}
	}
	
		d.switchTo().window(current);
		//d.close();
		d.quit();
		
	}

}
