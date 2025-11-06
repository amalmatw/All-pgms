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

public class Copypaste {
	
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
		d.get("https://www.danti.io/");
		d.manage().window().maximize();
		
	}
	
	@Test
	public void start()
	{
		d.findElement(By.xpath("//*[@id='logo-wrapper']/div/div[3]")).click();
		WebElement f1=d.findElement(By.id("customername"));
		f1.sendKeys("Tom");
		Actions act=new Actions(d);
		WebElement f2=d.findElement(By.id("customeremail"));
		
		act.keyDown(f1, Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL);
		act.keyDown(f1, Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL);
		act.keyDown(f2,Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL);
	act.perform();	
	}

}
