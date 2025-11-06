package test01;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Dragdrop {
	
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
		d.get("https://demo.guru99.com/test/drag_drop.html");
		d.manage().window().maximize();
	}
	
	@Test
	public void test()
	{
		WebElement loan=d.findElement(By.id("amt7"));
		WebElement account=d.findElement(By.id("fourth"));
		
		Actions act=new Actions(d);
		
		act.dragAndDrop(account, loan);
		act.perform();
		d.navigate().refresh();
		d.navigate().to("https://www.facebook.com");
	}
	

}
