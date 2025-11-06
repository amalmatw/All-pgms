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

public class Clicknos {
	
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
		d.get("https://jqueryui.com/resources/demos/droppable/default.html");
		d.manage().window().maximize();
		
	}
	
	@Test
	public void test01()
	{
//		WebElement rc=d.findElement(By.xpath("//*[contains(text(),'right click me')]"));
//		WebElement dc=d.findElement(By.xpath("//*[contains(text(),'Double-Click Me To See Alert')]"));
//		Actions act=new Actions(d);
//		//act.contextClick(rc);
//		act.doubleClick(dc);
//		act.perform();
//		//d.switchTo().alert().accept();
		
		//drag & drop
		Actions act=new Actions(d);
		WebElement o=d.findElement(By.xpath("//*[contains(text(),'Drag me to my target')]"));
		WebElement b=d.findElement(By.xpath("//div[@id='droppable']"));
		act.dragAndDrop(o, b);
		
		act.perform();
	}
	

}
