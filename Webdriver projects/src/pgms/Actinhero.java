package pgms;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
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

public class Actinhero {
	
	WebDriver d;
	
	@BeforeTest
	public void browser()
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
	public void test01() throws InterruptedException
	{
		//WebElement e=d.findElement(By.xpath("//*[@id=\"mainContent\"]/div[1]/ul/li[3]/a"));
		/*WebElement f=d.findElement(By.name("firstname"));
		f.sendKeys("John");
		WebElement l=d.findElement(By.name("lastname"));
		
		Actions act=new Actions(d);
		
		act.keyDown(f, Keys.CONTROL).sendKeys("A").keyUp(f, Keys.CONTROL);
		act.keyDown(f, Keys.CONTROL).sendKeys("X").keyUp(f, Keys.CONTROL);
		
		l.clear();
		act.keyDown(l, Keys.CONTROL).sendKeys("V").keyUp(l, Keys.CONTROL);
		act.perform();*/
		//WebElement r=d.findElement(By.xpath("//*[@id=\"authentication\"]/button"));
	//	d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement drg=d.findElement(By.xpath("//*[@id=\"credit1\"]"));
		WebElement drp=d.findElement(By.xpath("//*[@id=\"loan\"]/li"));
		Actions act=new Actions(d);
		
		//act.contextClick(r);
		//act.doubleClick(r);
	//	act.perform();
	//	d.findElement(By.xpath("//*[@id=\"authentication\"]/ul/li[3]/span")).click();
	//	Thread.sleep(5000);
	//	d.switchTo().alert().accept();
	
		
		
		
	/*	act.moveToElement(e);
		act.perform();
		Thread.sleep(5000);
		d.findElement(By.xpath("//*[@id=\"mainContent\"]/div[1]/ul/li[3]/div[2]/div[1]/nav[2]/ul/li[1]/a")).click();*/
		
		
			
			//explicit wait
			
			WebDriverWait w=new WebDriverWait(d,Duration.ofSeconds(60));
			
			w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"credit1\"]")));
			act.dragAndDrop(drg, drp);
			
			act.perform();
		
	}

}
