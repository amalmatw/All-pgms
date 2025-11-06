package pckg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Actionscc {
	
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
	//	d.get("https://www.ebay.com");
		//d.get("https://demoqa.com/text-box");
	//	d.get("https://demo.guru99.com/test/simple_context_menu.html");
		d.get("https://register.rediff.com/register/register.php?FormName=user_details");
		d.manage().window().maximize();
	}
	
	@Test
	public void start()
	{
	//	Actions act=new Actions(d);
		//WebElement s=d.findElement(By.xpath("//div[@id='vl-flyout-nav']/ul/li[3]"));
		//act.moveToElement(s);
		//act.perform();
		//s.click();
		Actions act=new Actions(d);
		WebElement f1=d.findElement(By.xpath("//table[@id='tblcrtac']/tbody/tr[3]/td[3]"));
		f1.sendKeys("John");
		WebElement f2=d.findElement(By.xpath("//table[@id='tblcrtac']/tbody/tr[7]/td[3]/input[1]"));
		
		
//		act.keyDown(f1, Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL);
//	     act.keyDown(f1, Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL);
//	     act.keyDown(f2, Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL);
	     
	//	WebElement r=d.findElement(By.xpath("//*[contains(text(),'right click me')]"));
	//act.contextClick(r);
	
//	WebElement dou=d.findElement(By.xpath("//*[contains(text(),'Double-Click Me To See Alert')]"));
	//act.doubleClick(dou);
		
//		act.keyDown(f1,Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL);
//		act.keyDown(f1,Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL);
//		act.keyDown(f2, Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL);
//		act.perform();
	}
	

}
