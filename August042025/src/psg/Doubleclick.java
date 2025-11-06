package psg;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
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

public class Doubleclick {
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
		//d.get("https://demoqa.com/buttons");
	//	d.get("https://demoqa.com/text-box");
	//	d.get("https://demoqa.com/droppable/");
		//d.get("https://demoqa.com/upload-download");
		d.get("https://demoqa.com/resizable");
		d.manage().window().maximize();
	}
	
	@Test
	public void test()
	{
//		WebElement dclick=d.findElement(By.id("doubleClickBtn"));
//		WebElement rclick=d.findElement(By.id("rightClickBtn"));
//		//WebElement dyclick=d.findElement(By.xpath("//*[@class='col-12 mt-4 col-md-6']/div[2]/div[3]"));
//		JavascriptExecutor js=(JavascriptExecutor)d;
//		js.executeScript("window.scrollBy(0,200)", " ");
//		Actions act=new Actions(d);
//	     act.doubleClick(dclick);
//	     act.contextClick(rclick);
//	     act.perform();
		
//		WebElement user=d.findElement(By.id("userName"));
//		user.sendKeys("James");
//		WebElement email=d.findElement(By.id("userEmail"));
//		
//		Actions act=new Actions(d);
//		act.keyDown(user, Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL);
//		act.keyDown(user, Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL);
//		act.keyDown(email,Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL);
//		act.perform();
	    
//		WebElement item=d.findElement(By.id("draggable"));
//		WebElement target=d.findElement(By.id("droppable"));
//		Actions act=new Actions(d);
//		act.dragAndDrop(item, target);
//		act.perform();
		JavascriptExecutor js=(JavascriptExecutor)d;
		js.executeScript("window.scrollBy(0,200)", " ");
//		WebElement dwnld=d.findElement(By.id("downloadButton"));
//	//	dwnld.click();
//		WebElement upld=d.findElement(By.id("uploadFile"));
//		upld.sendKeys("C:\\Users\\Techfriar\\OneDrive\\Documents\\Hi.docx");
		
		
		
		WebElement resize=d.findElement(By.id("resizableBoxWithRestriction"));
		js.executeScript("arguments[0].style.width='400px';arguments[0].style.height='300px';", resize);
		
	}
}
