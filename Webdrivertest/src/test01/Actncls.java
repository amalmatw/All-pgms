package test01;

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

public class Actncls {
	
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
		d.get("https://register.rediff.com/register/register.php?FormName=user_details");
		d.manage().window().maximize();
	}
	
	@Test
	public void test01()
	{
		Actions act=new Actions(d);
	//	Actions act=new Actions(d);
//		WebElement r=d.findElement(By.xpath("//*[@id='mainContent']/div/ul/li[2]"));
//		act.moveToElement(r);
//		act.perform();
		WebElement a=d.findElement(By.xpath("//*[@id='tblcrtac']/tbody/tr[3]/td[3]/input"));
	//	WebElement b=d.findElement(By.xpath("//*[@id='tblcrtac']/tbody/tr[7]/td[3]/input"));
		a.sendKeys("sam");
	//	act.keyDown(a,Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL);
	//	act.keyDown(a, Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL);
	//	act.keyDown(b, Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL);
	//	act.perform();
		
		WebElement f=d.findElement(By.xpath("//div[@id='div_altemail']/table/tbody/tr/td[3]"));
		
		act.keyDown(a, Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL);
		act.keyDown(a,Keys.CONTROL).sendKeys("x").keyUp(Keys.CONTROL);
		act.keyDown(f,Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL);
		act.perform();
		
		
	}

}
