package test01;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Mousehover {
	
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
		//d.get("https://www.ebay.com/");
		d.get("https://demo.guru99.com/test/simple_context_menu.html");
		d.manage().window().maximize();
	}
	
	@Test
	public void test01()
	{
		
		
//		WebElement elect=d.findElement(By.xpath("//ul[@class='vl-flyout-nav__container']/li[3]"));
		
//		act.moveToElement(elect);
//		
//		act.perform();
//		
//		d.findElement(By.xpath("//a[contains(text(),'register')]")).click();
		
//		WebElement name=d.findElement(By.id("name"));
//		name.sendKeys("tommy");
//		WebElement email=d.findElement(By.id("email"));
//		email.sendKeys("aaaa");
//		Actions act=new Actions(d);
//		act.keyDown(name, Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL);
//		act.keyDown(name, Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL);
//		act.keyDown(email,Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL);
//		act.perform();
		Actions act=new Actions(d);
	//	WebElement right=d.findElement(By.xpath("//*[contains(text(),'right click me')]"));
		WebElement dc=d.findElement(By.xpath("//*[contains(text(),'Double-Click Me To See Alert')]"));
		
//		act.contextClick(right);
		act.doubleClick(dc);
		act.perform();
		
		Alert a=d.switchTo().alert();
		System.out.println(a.getText());
		a.accept();
		

	}
	
	@AfterTest
	public void end()
	{
		d.close();
	}

}
