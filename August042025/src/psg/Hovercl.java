package psg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Hovercl {
	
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
	public void test1() throws Exception
	{
		WebElement elec=d.findElement(By.xpath("//ul[@class='vl-flyout-nav__container']/li[4]"));
		
		Actions act=new Actions(d);
		act.moveToElement(elec);
		act.perform();
		//Thread.sleep(10000);
	//	d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	//	=d.findElement(By.xpath("//ul[@class='vl-flyout-nav__container']/li[4]/div[2]/div/nav/ul/li[2]"));
		WebDriverWait w=new WebDriverWait(d,Duration.ofSeconds(40));
		w.until(ExpectedConditions.elementToBeClickable(By.xpath("//ul[@class='vl-flyout-nav__container']/li[4]/div[2]/div/nav/ul/li[2]")));
		WebElement cam=d.findElement(By.xpath("//ul[@class='vl-flyout-nav__container']/li[4]/div[2]/div/nav/ul/li[2]/a"));
		cam.click();
//		act.moveToElement(cam).click();
//		act.perform();
//		JavascriptExecutor js=(JavascriptExecutor)d;
//		js.executeScript("arguments[0].click();", cam);
	}

}
