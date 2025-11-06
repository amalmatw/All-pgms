package pckg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Dragndrop {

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
		d.get("https://practice.expandtesting.com/drag-and-drop");
		d.manage().window().maximize();
	}
	
	@Test
	public void strt() throws Exception
	{
	//	d.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		WebElement a=d.findElement(By.id("column-a"));
		WebElement b=d.findElement(By.id("column-b"));
		JavascriptExecutor js=(JavascriptExecutor)d;
		js.executeScript("window.scrollBy(0,400)", "");
		Actions act=new Actions(d);
	//	Thread.sleep(5000);
		WebDriverWait w=new WebDriverWait(d,Duration.ofSeconds(20));
		w.until(ExpectedConditions.elementToBeClickable(a));
		
		act.dragAndDrop(a, b);
		act.perform();
	}
}
