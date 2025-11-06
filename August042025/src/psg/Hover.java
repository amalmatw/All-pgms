package psg;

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

public class Hover {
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
		d.get("https://www.ebay.com/");
		d.manage().window().maximize();
	}
	
	@Test
	public void test1()
	{
		WebElement elec=d.findElement(By.xpath("//ul[@class='vl-flyout-nav__container']/li[5]"));
		
		Actions act=new Actions(d);
		act.moveToElement(elec);
		act.perform();
	}
}
