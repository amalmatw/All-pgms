package sp12;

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

public class Drclick {
	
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
		d.get("https://demoqa.com/droppable");
		d.manage().window().maximize();
	}
	
	@Test
	public void test()
	{
//		WebElement dclick=d.findElement(By.id("doubleClickBtn"));
//		WebElement rclick=d.findElement(By.id("rightClickBtn"));
//		
//		Actions act=new Actions(d);
//		
//		act.doubleClick(dclick);
//		act.contextClick(rclick);
//		act.perform();
//		d.findElement(By.id("downloadButton")).click();
//		d.findElement(By.id("uploadFile")).sendKeys("C:\\Users\\Techfriar\\Downloads\\sampleFile (3).jpeg");
		
		WebElement drag=d.findElement(By.id("draggable"));
		WebElement drop=d.findElement(By.id("droppable"));
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebDriverWait w=new WebDriverWait(d,Duration.ofSeconds(20));
		w.until(ExpectedConditions.elementToBeClickable(drop));
		
		JavascriptExecutor js=(JavascriptExecutor)d;
		js.executeScript("window.scrollBy(0,300)", "");
		Actions act=new Actions(d);
		act.dragAndDrop(drag, drop);
		act.perform();
		
	}
}
